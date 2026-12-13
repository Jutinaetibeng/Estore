package eStores;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    public class EstoreTest{

        @Test
        public void testUserCanBeCreated() {
            User user = new User("Tina", 25, "tina@gmail.com",
                    "12345", "08012345678", "Lagos");

            assertEquals("Tina", user.getName());
            assertEquals(25, user.getAge());
            assertEquals("tina@gmail.com", user.getEmailAddress());
            assertEquals("12345", user.getPassword());
            assertEquals("08012345678", user.getPhoneNumber());
            assertEquals("Lagos", user.getHomeAddress());
        }

        @Test
        public void testUserCanUpdateName() {
            User user = new User("Tina", 25, "tina@gmail.com", "12345", "08012345678", "Lagos");
            user.setName("Justina");
            assertEquals("Justina", user.getName());
        }

        @Test
        public void testUserCanUpdateAge() {
            User user = new User("Tina", 25, "tina@gmail.com","12345", "08012345678", "Lagos");
            user.setAge(26);
            assertEquals(26, user.getAge());
        }


        @Test
        public void testProductCanBeCreated() {
            Product product = new Product("P001", "Laptop", 500000,"HP Laptop", "Electronics");
            assertEquals("P001", product.getId());
            assertEquals("Laptop", product.getName());
            assertEquals(500000, product.getPrice());
            assertEquals("HP Laptop", product.getProductDescription());
            assertEquals("Electronics", product.getProductCategory());
        }

        @Test
        public void testProductCanUpdatePrice() {
            Product product = new Product("P001", "Laptop", 500000,"HP Laptop", "Electronics");
            product.setPrice(600000);
            assertEquals(600000, product.getPrice());
        }


        @Test
        public void testAdminCanBeCreated() {
            Admin admin = new Admin("Tina", 25, "tina@gmail.com","12345", "08012345678", "Lagos");
            assertEquals("Tina", admin.getName());
            assertEquals(25, admin.getAge());
            assertTrue(admin instanceof User);
        }


        @Test
        public void testSellerCanBeCreated() {
            Sellers seller = new Sellers("John", 30, "john@gmail.com","12345", "08011111111", "Abuja");
            assertEquals("John", seller.getName());
            assertEquals(30, seller.getAge());
            assertTrue(seller instanceof User);
        }


        @Test
        public void testCustomerCanBeCreated() {
            Customers customer = new Customers("Mary", 22, "mary@gmail.com",
                    "12345", "08022222222", "Lagos");

            assertEquals("Mary", customer.getName());
            assertEquals(22, customer.getAge());
            assertTrue(customer instanceof User);
        }


        @Test
        public void testShoppingCartCanBeCreated() {
            ShoppingCart<Product> cart = new ShoppingCart<>();

            assertNotNull(cart.getItems());
            assertTrue(cart.getItems().isEmpty());
        }

        @Test
        public void testShoppingCartCanStoreProducts() {
            ShoppingCart<Product> cart = new ShoppingCart<>();

            Product product = new Product("P001", "Laptop", 500000,
                    "HP Laptop", "Electronics");

            cart.getItems().add(product);

            assertEquals(1, cart.getItems().size());
            assertEquals("Laptop", cart.getItems().get(0).getName());
        }


        @Test
        public void testProductCategoriesExist() {
            assertEquals(ProductCategory.ELECTRONICS,
                    ProductCategory.valueOf("ELECTRONICS"));

            assertEquals(ProductCategory.GROCERIES,
                    ProductCategory.valueOf("GROCERIES"));

            assertEquals(ProductCategory.UTENSILS,
                    ProductCategory.valueOf("UTENSILS"));

            assertEquals(ProductCategory.CLOTHING,
                    ProductCategory.valueOf("CLOTHING"));
        }


        @Test
        public void testCardInfoCanBeCreated() {
            CardInfo card = new CardInfo("123456789",
                    "123", "12", "Tina", 2028);

            assertEquals("123456789", card.getCardNumber());
            assertEquals("123", card.getCvv());
            assertEquals("12", card.getExpirationMonth());
            assertEquals("Tina", card.getNameOnCard());
            assertEquals(2028, card.getExpirationYear());
        }

        @Test
        public void testCardInfoCanUpdateName() {
            CardInfo card = new CardInfo("123456789",
                    "123", "12", "Tina", 2028);

            card.setNameOnCard("Justina");

            assertEquals("Justina", card.getNameOnCard());
        }


        @Test
        public void testCardTypesExist() {
            assertEquals(CardType.MASTERCARD,
                    CardType.valueOf("MASTERCARD"));

            assertEquals(CardType.VISACARD,
                    CardType.valueOf("VISACARD"));

            assertEquals(CardType.VERVE,
                    CardType.valueOf("VERVE"));

            assertEquals(CardType.AMERICAEXPRESS,
                    CardType.valueOf("AMERICAEXPRESS"));
        }
    }



