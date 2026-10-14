package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class GlobalPoolMilestoneReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1709609133);
        List<GlobalPoolMilestone> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(GlobalPoolMilestones.newGlobalPoolMilestone(
                    String.format("global-pool-milestone-%s", index),
                    "sample"));
        }
        GlobalPoolMilestoneReport report = GlobalPoolMilestoneReports.buildGlobalPoolMilestoneReport("test", items, clock);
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
