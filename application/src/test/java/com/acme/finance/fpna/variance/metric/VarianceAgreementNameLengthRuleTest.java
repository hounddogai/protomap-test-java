package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VarianceAgreementNameLengthRule rule = new VarianceAgreementNameLengthRule(120);
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
