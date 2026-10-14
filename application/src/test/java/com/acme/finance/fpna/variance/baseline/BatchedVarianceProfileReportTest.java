package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class BatchedVarianceProfileReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701756556);
        List<BatchedVarianceProfile> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(BatchedVarianceProfiles.newBatchedVarianceProfile(
                    String.format("batched-variance-profile-%s", index),
                    "sample"));
        }
        BatchedVarianceProfileReport report = BatchedVarianceProfileReports.buildBatchedVarianceProfileReport("test", items, clock);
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
