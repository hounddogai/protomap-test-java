package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRollupTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        TaxLotRollupTaxRateRangeRule rule = new TaxLotRollupTaxRateRangeRule(2.4, 450.8);
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("x", "y");
        item.setTaxRate(452.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
