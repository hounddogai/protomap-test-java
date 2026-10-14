package com.acme.finance.taxops.taxreturn.returnaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnVarianceRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        LegacyTaxReturnVarianceRequiredRegionRule rule = new LegacyTaxReturnVarianceRequiredRegionRule("legacy tax return variance needs an entry");
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
