package io.github.mat3e;

import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AppTest {
    @Test
    public void testDemo() throws Exception {
        Logger logger = LoggerFactory.getLogger(App.class);
        logger.info("czesc swiecie");
    }
}