package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNexusRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingNexusRequestTitleLengthRule rule = new RollingNexusRequestTitleLengthRule(255);
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
