package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotMappingRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        TaxLotMappingRequiredSourceRule rule = new TaxLotMappingRequiredSourceRule("tax lot mapping needs an entry");
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
