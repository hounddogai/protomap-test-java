package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNexusCycleInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        SeasonalNexusCycleInterestRateRangeRule rule = new SeasonalNexusCycleInterestRateRangeRule(3.2, 4259.6);
        SeasonalNexusCycle item = SeasonalNexusCycles.newSeasonalNexusCycle("x", "y");
        item.setInterestRate(4261.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
