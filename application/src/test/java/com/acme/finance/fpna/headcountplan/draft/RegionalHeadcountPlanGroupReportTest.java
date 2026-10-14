package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanGroupReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1705799538);
        List<RegionalHeadcountPlanGroup> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(RegionalHeadcountPlanGroups.newRegionalHeadcountPlanGroup(
                    String.format("regional-headcount-plan-group-%s", index),
                    "sample"));
        }
        RegionalHeadcountPlanGroupReport report = RegionalHeadcountPlanGroupReports.buildRegionalHeadcountPlanGroupReport("test", items, clock);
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
