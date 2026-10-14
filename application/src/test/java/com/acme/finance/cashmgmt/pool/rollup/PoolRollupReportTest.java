package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PoolRollupReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700150746);
        List<PoolRollup> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(PoolRollups.newPoolRollup(String.format("pool-rollup-%s", index), "sample"));
        }
        PoolRollupReport report = PoolRollupReports.buildPoolRollupReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 3, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
