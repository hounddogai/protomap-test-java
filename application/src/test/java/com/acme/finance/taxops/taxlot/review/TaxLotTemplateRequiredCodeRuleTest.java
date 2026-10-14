package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotTemplateRequiredCodeRule rule = new TaxLotTemplateRequiredCodeRule("tax lot template needs this field");
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
