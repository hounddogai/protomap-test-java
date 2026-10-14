package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineMilestoneRequiredCodeRule rule = new CreditLineMilestoneRequiredCodeRule("credit line milestone needs this field");
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
