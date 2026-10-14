package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodClosePolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PeriodClosePolicyRequiredLabelRule rule = new PeriodClosePolicyRequiredLabelRule("period close policy needs this field");
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
