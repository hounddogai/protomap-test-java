package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAmortizationExceptionOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        WeightedAmortizationExceptionOwnerIdLengthRule rule = new WeightedAmortizationExceptionOwnerIdLengthRule(32);
        WeightedAmortizationException item = WeightedAmortizationExceptions.newWeightedAmortizationException("x", "y");
        item.setOwnerId("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
