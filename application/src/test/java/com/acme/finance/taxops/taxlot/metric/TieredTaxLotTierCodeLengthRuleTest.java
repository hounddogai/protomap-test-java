package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredTaxLotTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredTaxLotTierCodeLengthRule rule = new TieredTaxLotTierCodeLengthRule(16);
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
