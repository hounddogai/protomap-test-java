package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        SeasonalTaxReturnTemplateRegionLengthRule rule = new SeasonalTaxReturnTemplateRegionLengthRule(86400);
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("x", "y");
        item.setRegion("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
