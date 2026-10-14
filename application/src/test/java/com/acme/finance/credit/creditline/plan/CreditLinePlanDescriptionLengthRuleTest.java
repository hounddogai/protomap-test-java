package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLinePlanDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        CreditLinePlanDescriptionLengthRule rule = new CreditLinePlanDescriptionLengthRule(32);
        CreditLinePlan item = CreditLinePlans.newCreditLinePlan("x", "y");
        item.setDescription("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
