package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SeasonalTaxReturnTemplateFloorValueRangeRule rule = new SeasonalTaxReturnTemplateFloorValueRangeRule(4.8, 2594.8);
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("x", "y");
        item.setFloorValue(2596.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
