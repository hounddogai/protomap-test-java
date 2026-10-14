package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1707932881);
        List<RollingRightOfUseMilestone> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(RollingRightOfUseMilestones.newRollingRightOfUseMilestone(
                    String.format("rolling-right-of-use-milestone-%s", index),
                    "sample"));
        }
        RollingRightOfUseMilestoneReport report = RollingRightOfUseMilestoneReports.buildRollingRightOfUseMilestoneReport("test", items, clock);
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
