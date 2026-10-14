package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceMappingRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        StandalonePriceMappingRequiredSourceRule rule = new StandalonePriceMappingRequiredSourceRule("standalone price mapping needs an entry");
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
