package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        CappedStandalonePriceTemplateExternalRefLengthRule rule = new CappedStandalonePriceTemplateExternalRefLengthRule(86400);
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
