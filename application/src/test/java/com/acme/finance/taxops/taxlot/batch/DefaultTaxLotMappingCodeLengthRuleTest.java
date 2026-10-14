package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultTaxLotMappingCodeLengthRule rule = new DefaultTaxLotMappingCodeLengthRule(64);
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
