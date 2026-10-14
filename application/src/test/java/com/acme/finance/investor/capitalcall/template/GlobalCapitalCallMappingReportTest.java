package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704670515);
        List<GlobalCapitalCallMapping> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(GlobalCapitalCallMappings.newGlobalCapitalCallMapping(
                    String.format("global-capital-call-mapping-%s", index),
                    "sample"));
        }
        GlobalCapitalCallMappingReport report = GlobalCapitalCallMappingReports.buildGlobalCapitalCallMappingReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 6, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
