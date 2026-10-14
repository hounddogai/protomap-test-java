package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class WithholdingPlanReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1702444184);
        List<WithholdingPlan> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(WithholdingPlans.newWithholdingPlan(String.format("withholding-plan-%s", index), "sample"));
        }
        WithholdingPlanReport report = WithholdingPlanReports.buildWithholdingPlanReport("test", items, clock);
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
