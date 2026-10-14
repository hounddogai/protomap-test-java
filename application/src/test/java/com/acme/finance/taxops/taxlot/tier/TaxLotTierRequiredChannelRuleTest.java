package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTierRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        TaxLotTierRequiredChannelRule rule = new TaxLotTierRequiredChannelRule("tax lot tier needs a value");
        TaxLotTier item = TaxLotTiers.newTaxLotTier("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
