package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRecordDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        TaxLotRecordDiscountRangeRule rule = new TaxLotRecordDiscountRangeRule(2.8, 4298.5);
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("x", "y");
        item.setDiscount(4300.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
