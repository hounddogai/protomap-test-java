package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SpendLimitAgreementRequiredNameRule rule = new SpendLimitAgreementRequiredNameRule("spend limit agreement needs a value");
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
