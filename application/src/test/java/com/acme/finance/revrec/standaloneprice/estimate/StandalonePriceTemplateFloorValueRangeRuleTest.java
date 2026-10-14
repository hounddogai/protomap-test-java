package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTemplateFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        StandalonePriceTemplateFloorValueRangeRule rule = new StandalonePriceTemplateFloorValueRangeRule(7.7, 1045.2);
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("x", "y");
        item.setFloorValue(1046.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
