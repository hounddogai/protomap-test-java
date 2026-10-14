package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedStandalonePriceClaimNameLengthRule rule = new CappedStandalonePriceClaimNameLengthRule(86400);
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
