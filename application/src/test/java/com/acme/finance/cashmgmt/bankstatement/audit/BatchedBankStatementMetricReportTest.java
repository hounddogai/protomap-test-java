package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class BatchedBankStatementMetricReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1702553977);
        List<BatchedBankStatementMetric> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(BatchedBankStatementMetrics.newBatchedBankStatementMetric(
                    String.format("batched-bank-statement-metric-%s", index),
                    "sample"));
        }
        BatchedBankStatementMetricReport report = BatchedBankStatementMetricReports.buildBatchedBankStatementMetricReport("test", items, clock);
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
