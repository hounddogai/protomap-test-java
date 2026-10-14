package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralTemplateAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        CappedDeferralTemplateAttemptsRangeRule rule = new CappedDeferralTemplateAttemptsRangeRule(32, 255);
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
