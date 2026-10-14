package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotMappingExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        TaxLotMappingExpiresAtRangeRule rule = new TaxLotMappingExpiresAtRangeRule(32, 3600);
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
