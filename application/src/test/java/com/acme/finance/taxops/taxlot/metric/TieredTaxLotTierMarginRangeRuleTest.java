package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxLotTierMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        TieredTaxLotTierMarginRangeRule rule = new TieredTaxLotTierMarginRangeRule(1.3, 4245.9);
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("x", "y");
        item.setMargin(4247.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
