package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NexusClaimLabelLengthRule rule = new NexusClaimLabelLengthRule(86400);
        NexusClaim item = NexusClaims.newNexusClaim("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
