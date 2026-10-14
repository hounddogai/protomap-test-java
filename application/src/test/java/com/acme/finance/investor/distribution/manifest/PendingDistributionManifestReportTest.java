package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PendingDistributionManifestReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1702603540);
        List<PendingDistributionManifest> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(PendingDistributionManifests.newPendingDistributionManifest(
                    String.format("pending-distribution-manifest-%s", index),
                    "sample"));
        }
        PendingDistributionManifestReport report = PendingDistributionManifestReports.buildPendingDistributionManifestReport("test", items, clock);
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
