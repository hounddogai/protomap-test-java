package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SpendLimitAgreementLabelLengthRule rule = new SpendLimitAgreementLabelLengthRule(86400);
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
