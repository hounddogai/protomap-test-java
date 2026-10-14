package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RenewalTemplateRequiredTitleRule rule = new RenewalTemplateRequiredTitleRule("renewal template needs an entry");
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
