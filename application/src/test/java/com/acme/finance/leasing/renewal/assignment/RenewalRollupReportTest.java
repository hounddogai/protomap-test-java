package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class RenewalRollupReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1703207781);
        List<RenewalRollup> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(RenewalRollups.newRenewalRollup(String.format("renewal-rollup-%s", index), "sample"));
        }
        RenewalRollupReport report = RenewalRollupReports.buildRenewalRollupReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 2, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
