package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxLotTemplateNameLengthRule rule = new TaxLotTemplateNameLengthRule(120);
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
