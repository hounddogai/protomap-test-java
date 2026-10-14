package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNexusRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingNexusRequestCodeLengthRule rule = new RollingNexusRequestCodeLengthRule(16);
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
