package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        CappedStandalonePriceTemplateStartsAtRangeRule rule = new CappedStandalonePriceTemplateStartsAtRangeRule(16, 86400);
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
