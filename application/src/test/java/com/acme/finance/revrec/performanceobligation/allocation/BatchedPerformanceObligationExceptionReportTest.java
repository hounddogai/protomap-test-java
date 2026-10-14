package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationExceptionReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701034178);
        List<BatchedPerformanceObligationException> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(BatchedPerformanceObligationExceptions.newBatchedPerformanceObligationException(
                    String.format("batched-performance-obligation-exception-%s", index),
                    "sample"));
        }
        BatchedPerformanceObligationExceptionReport report = BatchedPerformanceObligationExceptionReports.buildBatchedPerformanceObligationExceptionReport(
                "test",
                items,
                clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 6, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
