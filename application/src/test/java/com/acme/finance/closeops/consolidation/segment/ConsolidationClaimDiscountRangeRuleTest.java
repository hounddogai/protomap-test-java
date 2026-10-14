package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationClaimDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ConsolidationClaimDiscountRangeRule rule = new ConsolidationClaimDiscountRangeRule(7.8, 2944.9);
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("x", "y");
        item.setDiscount(2946.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
