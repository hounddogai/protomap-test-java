package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RightOfUseAgreementCodeLengthRule rule = new RightOfUseAgreementCodeLengthRule(1000);
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
