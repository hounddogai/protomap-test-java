package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMilestoneNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CreditLineMilestoneNameLengthRule rule = new CreditLineMilestoneNameLengthRule(1000);
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
