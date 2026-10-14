package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAmortizationExceptionRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        WeightedAmortizationExceptionRequiredOwnerIdRule rule = new WeightedAmortizationExceptionRequiredOwnerIdRule("weighted amortization exception needs this field");
        WeightedAmortizationException item = WeightedAmortizationExceptions.newWeightedAmortizationException("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
