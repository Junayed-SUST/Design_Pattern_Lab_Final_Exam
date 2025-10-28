package simplejavacalculator;

import java.awt.Image;

/**
 *This class will return an image
 *from a binary data.
 */
//Used proxy pattern that's why Provides a placeholder to control access to another object, adding behavior such as caching, lazy loading or access control

interface BufferedImageCustom {
        void display();
}
class ImageProxy implements BufferedImageCustom {
        private final String url;
        private RealImage realImage;
        public ImageProxy(String url) { this.url = "/resources/icon/icon.png"; }
        public void display() {
                if (realImage == null) realImage = new RealImage(url);
                realImage.display();
        }
}

Image image = new ImageProxy("/resources/icon/icon.png");
// First call downloads
image.display();
// Second call uses cached RealImage
image.display();

//This is bad example Here Without caching, reloading an image results in unnecessary network requests.

/*class BufferedImageCustom {
   public Image imageReturn() 
      throws IOException {
      Image image;
      
      InputStream bis = getClass().getResourceAsStream("/resources/icon/icon.png");
      BufferedImage bImage2 = ImageIO.read(bis);
      image = bImage2;
      
      return image;
}
   }  
      */     

