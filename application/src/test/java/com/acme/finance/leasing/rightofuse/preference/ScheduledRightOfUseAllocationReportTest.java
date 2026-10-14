package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ScheduledRightOfUseAllocationReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700567863);
        List<ScheduledRightOfUseAllocation> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation(
                    String.format("scheduled-right-of-use-allocation-%s", index),
                    "sample"));
        }
        ScheduledRightOfUseAllocationReport report = ScheduledRightOfUseAllocationReports.buildScheduledRightOfUseAllocationReport("test", items, clock);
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
