package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLinePlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CreditLinePlanLabelLengthRule rule = new CreditLinePlanLabelLengthRule(16);
        CreditLinePlan item = CreditLinePlans.newCreditLinePlan("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
