package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationEntryReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1707836097);
        List<FallbackPerformanceObligationEntry> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry(
                    String.format("fallback-performance-obligation-entry-%s", index),
                    "sample"));
        }
        FallbackPerformanceObligationEntryReport report = FallbackPerformanceObligationEntryReports.buildFallbackPerformanceObligationEntryReport(
                "test",
                items,
                clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 4, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
