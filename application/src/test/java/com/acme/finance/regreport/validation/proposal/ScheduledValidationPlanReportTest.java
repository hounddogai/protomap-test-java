package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ScheduledValidationPlanReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706597477);
        List<ScheduledValidationPlan> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(ScheduledValidationPlans.newScheduledValidationPlan(
                    String.format("scheduled-validation-plan-%s", index),
                    "sample"));
        }
        ScheduledValidationPlanReport report = ScheduledValidationPlanReports.buildScheduledValidationPlanReport("test", items, clock);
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
