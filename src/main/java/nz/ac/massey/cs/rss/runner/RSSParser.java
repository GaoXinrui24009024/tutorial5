package nz.ac.massey.cs.rss.runner;

import nz.ac.massey.cs.sdc.parsers.Rss;
import nz.ac.massey.cs.sdc.parsers.RssChannel;
import nz.ac.massey.cs.sdc.parsers.RssItem;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.util.List;

public class RSSParser {
    public static void main(String[] args) {
        try {
            // Create JAXB context
            JAXBContext context = JAXBContext.newInstance("nz.ac.massey.cs.sdc.parsers");
            Unmarshaller unmarshaller = context.createUnmarshaller();

            // Parse XML file
            File xmlFile = new File("media-technology.xml");
            Rss rss = (Rss) unmarshaller.unmarshal(xmlFile);

            // Get channel and items
            RssChannel channel = rss.getChannel();
            List<RssItem> items = channel.getItem();

            // Iterate and output each item's information
            for (RssItem item : items) {
                // Extract information from getTitleOrDescriptionOrLink list
                List<Object> elements = item.getTitleOrDescriptionOrLink();

                String title = "";
                String description = "";
                String link = "";

                for (Object element : elements) {
                    if (element instanceof JAXBElement) {
                        JAXBElement<?> jaxbElement = (JAXBElement<?>) element;
                        String elementName = jaxbElement.getName().getLocalPart();
                        Object value = jaxbElement.getValue();

                        if ("title".equals(elementName)) {
                            title = value.toString();
                        } else if ("description".equals(elementName)) {
                            description = value.toString();
                        } else if ("link".equals(elementName)) {
                            link = value.toString();
                        }
                    }
                }

                System.out.println("title: " + title );
                System.out.println("description: ");
                System.out.println("    " + description.trim());
                System.out.println();
                System.out.println("link: " + link);
                System.out.println();
            }

            System.out.println("Total items parsed: " + items.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}