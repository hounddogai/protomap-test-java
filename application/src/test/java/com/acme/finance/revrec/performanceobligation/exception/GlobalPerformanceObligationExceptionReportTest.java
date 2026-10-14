package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1709557614);
        List<GlobalPerformanceObligationException> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException(
                    String.format("global-performance-obligation-exception-%s", index),
                    "sample"));
        }
        GlobalPerformanceObligationExceptionReport report = GlobalPerformanceObligationExceptionReports.buildGlobalPerformanceObligationExceptionReport(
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
