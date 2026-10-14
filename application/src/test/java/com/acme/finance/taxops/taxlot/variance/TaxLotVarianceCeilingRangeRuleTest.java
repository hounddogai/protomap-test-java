package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotVarianceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        TaxLotVarianceCeilingRangeRule rule = new TaxLotVarianceCeilingRangeRule(9.1, 4295.6);
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("x", "y");
        item.setCeiling(4297.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
