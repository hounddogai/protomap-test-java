package com.acme.finance.cashmgmt.pool.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolClaimTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PoolClaimTaxRateRangeRule rule = new PoolClaimTaxRateRangeRule(1.0, 590.0);
        PoolClaim item = PoolClaims.newPoolClaim("x", "y");
        item.setTaxRate(591.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
