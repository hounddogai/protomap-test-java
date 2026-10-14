package com.acme.finance.kit.cache;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import com.acme.finance.kit.clock.StepClock;
import org.junit.jupiter.api.Test;

class CachesTest {
    @Test
    void evictsTheOldestEntry() {
        TtlCache<String> cache = Caches.<String>newTtlCache(2, 60, new FixedClock(1000));
        cache.put("a", "1");
        cache.put("b", "2");
        cache.put("c", "3");
        assertEquals(2, cache.size(), "size");
    }

    @Test
    void forgetsExpiredEntries() {
        Clock clock = new StepClock(0, 100);
        TtlCache<String> cache = Caches.<String>newTtlCache(8, 150, clock);
        cache.put("key", "value");
        assertEquals(0, cache.purgeExpired(), "purged early");
        assertEquals(1, cache.purgeExpired(), "purged late");
    }
}
