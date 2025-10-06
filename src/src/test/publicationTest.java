package test;

import org.junit.jupiter.api.Test;

import java.publication;
import java.time.LocalDateTime;

public class publicationTest {
    @Test
    public void publicationTest(){
        publication publication = new publication(LocalDateTime.now(),"souvenir");
    }
}
