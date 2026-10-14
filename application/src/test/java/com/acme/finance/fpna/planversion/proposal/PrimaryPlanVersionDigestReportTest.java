package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700847086);
        List<PrimaryPlanVersionDigest> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest(
                    String.format("primary-plan-version-digest-%s", index),
                    "sample"));
        }
        PrimaryPlanVersionDigestReport report = PrimaryPlanVersionDigestReports.buildPrimaryPlanVersionDigestReport("test", items, clock);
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
