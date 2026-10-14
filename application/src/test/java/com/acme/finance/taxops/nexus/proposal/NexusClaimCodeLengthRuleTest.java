package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusClaimCodeLengthRule rule = new NexusClaimCodeLengthRule(86400);
        NexusClaim item = NexusClaims.newNexusClaim("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
