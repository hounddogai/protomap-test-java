package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxReturnTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingTaxReturnTemplateRequiredTitleRule rule = new PendingTaxReturnTemplateRequiredTitleRule("pending tax return template needs a value");
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
