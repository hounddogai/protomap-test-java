package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodClosePolicyValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PeriodClosePolicyValueDateRangeRule rule = new PeriodClosePolicyValueDateRangeRule(80, 3600);
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
