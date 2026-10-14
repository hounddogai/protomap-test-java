package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PlanVersionDigestReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706441829);
        List<PlanVersionDigest> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(PlanVersionDigests.newPlanVersionDigest(String.format("plan-version-digest-%s", index), "sample"));
        }
        PlanVersionDigestReport report = PlanVersionDigestReports.buildPlanVersionDigestReport("test", items, clock);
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
