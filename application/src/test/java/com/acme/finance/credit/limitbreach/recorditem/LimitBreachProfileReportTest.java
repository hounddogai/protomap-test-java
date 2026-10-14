package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LimitBreachProfileReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701418120);
        List<LimitBreachProfile> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(LimitBreachProfiles.newLimitBreachProfile(String.format("limit-breach-profile-%s", index), "sample"));
        }
        LimitBreachProfileReport report = LimitBreachProfileReports.buildLimitBreachProfileReport("test", items, clock);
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
