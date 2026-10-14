package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackContractExceptionUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        FallbackContractExceptionUnitLengthRule rule = new FallbackContractExceptionUnitLengthRule(16);
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("x", "y");
        item.setUnit("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
