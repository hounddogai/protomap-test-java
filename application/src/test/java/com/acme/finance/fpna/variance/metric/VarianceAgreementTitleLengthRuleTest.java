package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VarianceAgreementTitleLengthRule rule = new VarianceAgreementTitleLengthRule(255);
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
