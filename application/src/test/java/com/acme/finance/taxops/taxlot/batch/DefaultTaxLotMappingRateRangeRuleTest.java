package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        DefaultTaxLotMappingRateRangeRule rule = new DefaultTaxLotMappingRateRangeRule(4.5, 4310.4);
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("x", "y");
        item.setRate(4311.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
