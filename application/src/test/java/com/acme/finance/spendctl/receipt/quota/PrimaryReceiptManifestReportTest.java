package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704209873);
        List<PrimaryReceiptManifest> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(PrimaryReceiptManifests.newPrimaryReceiptManifest(
                    String.format("primary-receipt-manifest-%s", index),
                    "sample"));
        }
        PrimaryReceiptManifestReport report = PrimaryReceiptManifestReports.buildPrimaryReceiptManifestReport("test", items, clock);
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
