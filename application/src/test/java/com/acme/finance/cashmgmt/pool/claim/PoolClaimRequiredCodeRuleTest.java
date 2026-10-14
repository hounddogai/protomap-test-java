package com.acme.finance.cashmgmt.pool.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolClaimRequiredCodeRule rule = new PoolClaimRequiredCodeRule("pool claim needs an entry");
        PoolClaim item = PoolClaims.newPoolClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
