package ru.gulash.home;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        var value = new Value();

/*        Устаревший вариант
        if (logger.isDebugEnabled()) {
            logger.debug("Hello logging:" + value);
        }*/

        System.out.println("concat");
        // Проблема в том, что: конкатенация выполняется в любом случае
        log.trace("Hello logging:" + value.expensive("concat"));

        System.out.println("placeholder");
        // Проблема в том, что: для "value" всегда вычисляется объект
        // если объект сложный, то можем получить лишние действия.
        log.trace("Hello logging:{}", value.expensive("placeholder"));

        System.out.println("supplier");
        // Проблем нет, всё вычисляется лениво
        log.atTrace()
            .setMessage("Hello logging atTrace:{}")
            .addArgument(() -> value.expensive("supplier"))
            .log();
    }
}

class Value {
    public Integer expensive(String s) {
        System.out.printf("called Value.expensive(%s)%n", s);
        return Math.abs(s.hashCode());
    }
}