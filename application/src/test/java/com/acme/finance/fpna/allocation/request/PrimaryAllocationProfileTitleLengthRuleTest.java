package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationProfileTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryAllocationProfileTitleLengthRule rule = new PrimaryAllocationProfileTitleLengthRule(3600);
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
