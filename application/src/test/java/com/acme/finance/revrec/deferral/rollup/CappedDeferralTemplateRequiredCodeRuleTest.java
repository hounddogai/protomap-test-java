package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedDeferralTemplateRequiredCodeRule rule = new CappedDeferralTemplateRequiredCodeRule("capped deferral template needs a value");
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
