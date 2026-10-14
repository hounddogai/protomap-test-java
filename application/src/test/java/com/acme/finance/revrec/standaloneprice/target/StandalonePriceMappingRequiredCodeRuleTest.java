package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceMappingRequiredCodeRule rule = new StandalonePriceMappingRequiredCodeRule("standalone price mapping needs an entry");
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
