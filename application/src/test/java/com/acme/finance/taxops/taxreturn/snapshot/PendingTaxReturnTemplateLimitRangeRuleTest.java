package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxReturnTemplateLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        PendingTaxReturnTemplateLimitRangeRule rule = new PendingTaxReturnTemplateLimitRangeRule(120, 86400);
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
