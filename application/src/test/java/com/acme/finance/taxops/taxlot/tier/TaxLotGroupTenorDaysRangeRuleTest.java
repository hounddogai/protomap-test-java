package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotGroupTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        TaxLotGroupTenorDaysRangeRule rule = new TaxLotGroupTenorDaysRangeRule(64, 1000);
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
