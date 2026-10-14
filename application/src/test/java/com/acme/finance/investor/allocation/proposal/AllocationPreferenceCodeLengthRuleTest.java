package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationPreferenceCodeLengthRule rule = new AllocationPreferenceCodeLengthRule(1000);
        AllocationPreference item = AllocationPreferences.newAllocationPreference("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
