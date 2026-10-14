package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotMappingUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        TaxLotMappingUpdatedAtRangeRule rule = new TaxLotMappingUpdatedAtRangeRule(16, 255);
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
