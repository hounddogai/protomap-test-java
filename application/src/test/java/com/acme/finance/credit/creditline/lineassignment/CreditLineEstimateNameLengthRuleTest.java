package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CreditLineEstimateNameLengthRule rule = new CreditLineEstimateNameLengthRule(3600);
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
