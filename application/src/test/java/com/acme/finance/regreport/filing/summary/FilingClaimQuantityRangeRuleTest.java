package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingClaimQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FilingClaimQuantityRangeRule rule = new FilingClaimQuantityRangeRule(3600, 86400);
        FilingClaim item = FilingClaims.newFilingClaim("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
