package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachLedgerRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        LimitBreachLedgerRateRangeRule rule = new LimitBreachLedgerRateRangeRule(9.4, 2557.5);
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("x", "y");
        item.setRate(2559.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
