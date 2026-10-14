package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBankStatementAgreementScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ScheduledBankStatementAgreementScoreRangeRule rule = new ScheduledBankStatementAgreementScoreRangeRule(6.8, 1426.1);
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("x", "y");
        item.setScore(1427.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
