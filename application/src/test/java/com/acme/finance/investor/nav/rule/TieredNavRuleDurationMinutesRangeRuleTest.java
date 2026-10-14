package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNavRuleDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        TieredNavRuleDurationMinutesRangeRule rule = new TieredNavRuleDurationMinutesRangeRule(16, 80);
        TieredNavRule item = TieredNavRules.newTieredNavRule("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
