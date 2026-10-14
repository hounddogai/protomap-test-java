package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredTaxLotTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredTaxLotTierRequiredCodeRule rule = new TieredTaxLotTierRequiredCodeRule("tiered tax lot tier needs this field");
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
