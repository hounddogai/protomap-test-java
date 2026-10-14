package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RightOfUseAgreementRequiredNameRule rule = new RightOfUseAgreementRequiredNameRule("right of use agreement needs a value");
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
