package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationExceptionRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        PrimaryAllocationExceptionRequiredSourceRule rule = new PrimaryAllocationExceptionRequiredSourceRule("primary allocation exception needs this field");
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
