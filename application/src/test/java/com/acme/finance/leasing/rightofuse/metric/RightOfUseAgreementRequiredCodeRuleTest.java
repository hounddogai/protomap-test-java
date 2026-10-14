package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseAgreementRequiredCodeRule rule = new RightOfUseAgreementRequiredCodeRule("right of use agreement needs an entry");
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
