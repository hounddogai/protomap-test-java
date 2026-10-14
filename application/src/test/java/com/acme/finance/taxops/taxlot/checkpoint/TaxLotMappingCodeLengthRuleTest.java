package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxLotMappingCodeLengthRule rule = new TaxLotMappingCodeLengthRule(120);
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
