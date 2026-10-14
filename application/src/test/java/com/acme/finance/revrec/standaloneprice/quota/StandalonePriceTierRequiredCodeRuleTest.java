package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceTierRequiredCodeRule rule = new StandalonePriceTierRequiredCodeRule("standalone price tier needs this field");
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
