package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DeferralAgreementRequiredLabelRule rule = new DeferralAgreementRequiredLabelRule("deferral agreement needs this field");
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
