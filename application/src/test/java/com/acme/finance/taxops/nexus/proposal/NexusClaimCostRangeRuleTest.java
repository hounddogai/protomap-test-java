package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusClaimCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        NexusClaimCostRangeRule rule = new NexusClaimCostRangeRule(6.2, 3176.4);
        NexusClaim item = NexusClaims.newNexusClaim("x", "y");
        item.setCost(3177.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
