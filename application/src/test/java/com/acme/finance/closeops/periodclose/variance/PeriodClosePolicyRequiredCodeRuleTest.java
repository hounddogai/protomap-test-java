package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodClosePolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodClosePolicyRequiredCodeRule rule = new PeriodClosePolicyRequiredCodeRule("period close policy needs an entry");
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
