package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedStandalonePriceTemplateNameLengthRule rule = new CappedStandalonePriceTemplateNameLengthRule(16);
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
