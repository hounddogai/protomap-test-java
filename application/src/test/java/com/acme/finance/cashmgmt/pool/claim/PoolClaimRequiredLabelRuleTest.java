package com.acme.finance.cashmgmt.pool.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PoolClaimRequiredLabelRule rule = new PoolClaimRequiredLabelRule("pool claim needs an entry");
        PoolClaim item = PoolClaims.newPoolClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
