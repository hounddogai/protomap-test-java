package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralTemplateRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        CappedDeferralTemplateRequiredEntityCodeRule rule = new CappedDeferralTemplateRequiredEntityCodeRule("capped deferral template needs a value");
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
