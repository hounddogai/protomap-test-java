package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalTaxReturnTemplateCodeLengthRule rule = new SeasonalTaxReturnTemplateCodeLengthRule(16);
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
