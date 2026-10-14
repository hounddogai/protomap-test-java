package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceAgreementCodeLengthRule rule = new VarianceAgreementCodeLengthRule(120);
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
