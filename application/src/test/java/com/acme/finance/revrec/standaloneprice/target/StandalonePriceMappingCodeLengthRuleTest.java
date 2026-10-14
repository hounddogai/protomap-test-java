package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceMappingCodeLengthRule rule = new StandalonePriceMappingCodeLengthRule(64);
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
