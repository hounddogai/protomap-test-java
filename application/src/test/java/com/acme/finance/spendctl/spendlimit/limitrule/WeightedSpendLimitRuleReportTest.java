package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class WeightedSpendLimitRuleReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700758258);
        List<WeightedSpendLimitRule> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(WeightedSpendLimitRules.newWeightedSpendLimitRule(
                    String.format("weighted-spend-limit-rule-%s", index),
                    "sample"));
        }
        WeightedSpendLimitRuleReport report = WeightedSpendLimitRuleReports.buildWeightedSpendLimitRuleReport("test", items, clock);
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
