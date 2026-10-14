package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralTemplateRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CappedDeferralTemplateRequiredSummaryRule rule = new CappedDeferralTemplateRequiredSummaryRule("capped deferral template needs an entry");
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
