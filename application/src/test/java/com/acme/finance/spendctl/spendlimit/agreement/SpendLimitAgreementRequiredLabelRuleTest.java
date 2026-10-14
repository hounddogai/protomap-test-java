package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SpendLimitAgreementRequiredLabelRule rule = new SpendLimitAgreementRequiredLabelRule("spend limit agreement needs a value");
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
