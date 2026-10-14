package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReceiptAgreementPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ScheduledReceiptAgreementPrincipalRangeRule rule = new ScheduledReceiptAgreementPrincipalRangeRule(7.4, 1071.6);
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("x", "y");
        item.setPrincipal(1073.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
