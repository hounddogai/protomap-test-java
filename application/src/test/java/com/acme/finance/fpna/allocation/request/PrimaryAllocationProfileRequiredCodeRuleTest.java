package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryAllocationProfileRequiredCodeRule rule = new PrimaryAllocationProfileRequiredCodeRule("primary allocation profile needs this field");
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
