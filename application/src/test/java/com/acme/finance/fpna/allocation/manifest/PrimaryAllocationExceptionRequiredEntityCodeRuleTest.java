package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationExceptionRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PrimaryAllocationExceptionRequiredEntityCodeRule rule = new PrimaryAllocationExceptionRequiredEntityCodeRule("primary allocation exception needs this field");
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
