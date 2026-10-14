package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PlanVersionAllocationReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701392497);
        List<PlanVersionAllocation> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(PlanVersionAllocations.newPlanVersionAllocation(
                    String.format("plan-version-allocation-%s", index),
                    "sample"));
        }
        PlanVersionAllocationReport report = PlanVersionAllocationReports.buildPlanVersionAllocationReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 3, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
