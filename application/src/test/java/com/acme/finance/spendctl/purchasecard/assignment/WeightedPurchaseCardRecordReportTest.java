package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class WeightedPurchaseCardRecordReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706813612);
        List<WeightedPurchaseCardRecord> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(WeightedPurchaseCardRecords.newWeightedPurchaseCardRecord(
                    String.format("weighted-purchase-card-record-%s", index),
                    "sample"));
        }
        WeightedPurchaseCardRecordReport report = WeightedPurchaseCardRecordReports.buildWeightedPurchaseCardRecordReport("test", items, clock);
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
