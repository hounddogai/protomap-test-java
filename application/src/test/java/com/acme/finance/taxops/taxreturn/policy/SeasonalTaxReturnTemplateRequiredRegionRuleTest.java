package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        SeasonalTaxReturnTemplateRequiredRegionRule rule = new SeasonalTaxReturnTemplateRequiredRegionRule("seasonal tax return template needs this field");
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
