package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusClaimRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        NexusClaimRequiredPhoneRule rule = new NexusClaimRequiredPhoneRule("nexus claim needs an entry");
        NexusClaim item = NexusClaims.newNexusClaim("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
