package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TaxLotVarianceRequiredLabelRule rule = new TaxLotVarianceRequiredLabelRule("tax lot variance needs this field");
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
