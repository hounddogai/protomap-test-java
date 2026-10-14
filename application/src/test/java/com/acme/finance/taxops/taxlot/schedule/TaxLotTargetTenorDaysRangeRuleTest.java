package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotTargetTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        TaxLotTargetTenorDaysRangeRule rule = new TaxLotTargetTenorDaysRangeRule(255, 86400);
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
