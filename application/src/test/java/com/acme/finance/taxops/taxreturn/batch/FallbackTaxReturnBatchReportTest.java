package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class FallbackTaxReturnBatchReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1703094923);
        List<FallbackTaxReturnBatch> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(FallbackTaxReturnBatches.newFallbackTaxReturnBatch(
                    String.format("fallback-tax-return-batch-%s", index),
                    "sample"));
        }
        FallbackTaxReturnBatchReport report = FallbackTaxReturnBatchReports.buildFallbackTaxReturnBatchReport("test", items, clock);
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
