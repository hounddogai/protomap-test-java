package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxLotTierTitleLengthRule rule = new TaxLotTierTitleLengthRule(86400);
        TaxLotTier item = TaxLotTiers.newTaxLotTier("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
