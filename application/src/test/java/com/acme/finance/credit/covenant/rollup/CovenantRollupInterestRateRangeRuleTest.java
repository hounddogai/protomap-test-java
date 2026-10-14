package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantRollupInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        CovenantRollupInterestRateRangeRule rule = new CovenantRollupInterestRateRangeRule(1.8, 3979.5);
        CovenantRollup item = CovenantRollups.newCovenantRollup("x", "y");
        item.setInterestRate(3981.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
