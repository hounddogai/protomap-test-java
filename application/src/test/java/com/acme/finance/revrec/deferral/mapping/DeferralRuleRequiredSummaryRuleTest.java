package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRuleRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        DeferralRuleRequiredSummaryRule rule = new DeferralRuleRequiredSummaryRule("deferral rule needs an entry");
        DeferralRule item = DeferralRules.newDeferralRule("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
