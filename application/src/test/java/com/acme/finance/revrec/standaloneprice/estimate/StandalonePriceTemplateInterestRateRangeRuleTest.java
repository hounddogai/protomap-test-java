package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTemplateInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        StandalonePriceTemplateInterestRateRangeRule rule = new StandalonePriceTemplateInterestRateRangeRule(4.6, 3110.3);
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("x", "y");
        item.setInterestRate(3111.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
