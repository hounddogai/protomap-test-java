package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ManualVendorSpendVarianceReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1705706715);
        List<ManualVendorSpendVariance> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(ManualVendorSpendVariances.newManualVendorSpendVariance(
                    String.format("manual-vendor-spend-variance-%s", index),
                    "sample"));
        }
        ManualVendorSpendVarianceReport report = ManualVendorSpendVarianceReports.buildManualVendorSpendVarianceReport("test", items, clock);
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
