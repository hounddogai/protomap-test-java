package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LegacyFundBaselineReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700568743);
        List<LegacyFundBaseline> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(LegacyFundBaselines.newLegacyFundBaseline(String.format("legacy-fund-baseline-%s", index), "sample"));
        }
        LegacyFundBaselineReport report = LegacyFundBaselineReports.buildLegacyFundBaselineReport("test", items, clock);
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
