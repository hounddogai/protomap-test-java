package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotVarianceQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        TaxLotVarianceQuantityRangeRule rule = new TaxLotVarianceQuantityRangeRule(80, 1000);
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
