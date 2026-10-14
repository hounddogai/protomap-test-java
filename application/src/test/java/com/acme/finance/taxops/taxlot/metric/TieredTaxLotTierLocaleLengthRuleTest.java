package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredTaxLotTierLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        TieredTaxLotTierLocaleLengthRule rule = new TieredTaxLotTierLocaleLengthRule(120);
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("x", "y");
        item.setLocale("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
