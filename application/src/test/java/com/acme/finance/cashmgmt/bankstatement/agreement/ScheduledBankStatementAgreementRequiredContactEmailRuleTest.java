package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledBankStatementAgreementRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ScheduledBankStatementAgreementRequiredContactEmailRule rule = new ScheduledBankStatementAgreementRequiredContactEmailRule(
                "scheduled bank statement agreement needs this field");
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
