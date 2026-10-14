package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SpendLimitAgreementNameLengthRule rule = new SpendLimitAgreementNameLengthRule(16);
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
