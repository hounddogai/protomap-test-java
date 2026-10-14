package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNexusRequestRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        RollingNexusRequestRequiredGlAccountRule rule = new RollingNexusRequestRequiredGlAccountRule("rolling nexus request needs an entry");
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
