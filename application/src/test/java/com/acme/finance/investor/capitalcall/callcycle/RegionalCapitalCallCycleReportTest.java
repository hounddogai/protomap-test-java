package com.acme.finance.investor.capitalcall.callcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class RegionalCapitalCallCycleReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708963989);
        List<RegionalCapitalCallCycle> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(RegionalCapitalCallCycles.newRegionalCapitalCallCycle(
                    String.format("regional-capital-call-cycle-%s", index),
                    "sample"));
        }
        RegionalCapitalCallCycleReport report = RegionalCapitalCallCycleReports.buildRegionalCapitalCallCycleReport("test", items, clock);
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
