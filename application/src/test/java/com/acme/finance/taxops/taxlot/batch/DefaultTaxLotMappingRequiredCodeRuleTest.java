package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultTaxLotMappingRequiredCodeRule rule = new DefaultTaxLotMappingRequiredCodeRule("default tax lot mapping needs this field");
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
