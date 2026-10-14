package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusClaimCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        NexusClaimCreatedAtRangeRule rule = new NexusClaimCreatedAtRangeRule(64, 3600);
        NexusClaim item = NexusClaims.newNexusClaim("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
