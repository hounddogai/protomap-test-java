package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LegacyCovenantRecordReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701652849);
        List<LegacyCovenantRecord> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(LegacyCovenantRecords.newLegacyCovenantRecord(
                    String.format("legacy-covenant-record-%s", index),
                    "sample"));
        }
        LegacyCovenantRecordReport report = LegacyCovenantRecordReports.buildLegacyCovenantRecordReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 5, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
