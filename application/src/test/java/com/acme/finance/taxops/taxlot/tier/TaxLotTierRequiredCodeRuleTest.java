package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotTierRequiredCodeRule rule = new TaxLotTierRequiredCodeRule("tax lot tier needs a value");
        TaxLotTier item = TaxLotTiers.newTaxLotTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
