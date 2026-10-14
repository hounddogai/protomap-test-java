package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        SeasonalTaxReturnTemplateExternalRefLengthRule rule = new SeasonalTaxReturnTemplateExternalRefLengthRule(3600);
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("x", "y");
        item.setExternalRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
