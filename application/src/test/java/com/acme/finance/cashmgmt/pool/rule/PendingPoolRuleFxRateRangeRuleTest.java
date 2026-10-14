package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPoolRuleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PendingPoolRuleFxRateRangeRule rule = new PendingPoolRuleFxRateRangeRule(8.6, 531.3);
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("x", "y");
        item.setFxRate(532.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
