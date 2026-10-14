package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationProfileLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryAllocationProfileLabelLengthRule rule = new PrimaryAllocationProfileLabelLengthRule(1000);
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
