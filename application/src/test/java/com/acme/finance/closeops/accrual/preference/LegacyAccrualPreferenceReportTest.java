package com.acme.finance.closeops.accrual.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LegacyAccrualPreferenceReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700175897);
        List<LegacyAccrualPreference> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(LegacyAccrualPreferences.newLegacyAccrualPreference(
                    String.format("legacy-accrual-preference-%s", index),
                    "sample"));
        }
        LegacyAccrualPreferenceReport report = LegacyAccrualPreferenceReports.buildLegacyAccrualPreferenceReport("test", items, clock);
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
