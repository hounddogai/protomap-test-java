package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceClaimDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CappedStandalonePriceClaimDiscountRangeRule rule = new CappedStandalonePriceClaimDiscountRangeRule(9.1, 4103.7);
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("x", "y");
        item.setDiscount(4105.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
