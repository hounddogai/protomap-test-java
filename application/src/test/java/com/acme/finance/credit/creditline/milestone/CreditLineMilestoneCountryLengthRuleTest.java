package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMilestoneCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        CreditLineMilestoneCountryLengthRule rule = new CreditLineMilestoneCountryLengthRule(3600);
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
