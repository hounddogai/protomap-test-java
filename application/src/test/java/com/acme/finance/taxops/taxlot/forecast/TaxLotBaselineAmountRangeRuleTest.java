package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotBaselineAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        TaxLotBaselineAmountRangeRule rule = new TaxLotBaselineAmountRangeRule(7.1, 3788.5);
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("x", "y");
        item.setAmount(3790.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
