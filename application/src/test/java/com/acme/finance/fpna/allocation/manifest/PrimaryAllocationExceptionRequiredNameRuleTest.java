package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryAllocationExceptionRequiredNameRule rule = new PrimaryAllocationExceptionRequiredNameRule("primary allocation exception needs a value");
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
