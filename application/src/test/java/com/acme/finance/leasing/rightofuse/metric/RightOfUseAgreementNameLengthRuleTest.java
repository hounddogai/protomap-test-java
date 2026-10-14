package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RightOfUseAgreementNameLengthRule rule = new RightOfUseAgreementNameLengthRule(120);
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
