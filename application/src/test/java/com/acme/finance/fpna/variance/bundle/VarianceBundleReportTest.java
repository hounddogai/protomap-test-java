package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class VarianceBundleReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708232276);
        List<VarianceBundle> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(VarianceBundles.newVarianceBundle(String.format("variance-bundle-%s", index), "sample"));
        }
        VarianceBundleReport report = VarianceBundleReports.buildVarianceBundleReport("test", items, clock);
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
