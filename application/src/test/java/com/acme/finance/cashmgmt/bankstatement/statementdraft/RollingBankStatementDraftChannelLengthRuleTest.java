package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        RollingBankStatementDraftChannelLengthRule rule = new RollingBankStatementDraftChannelLengthRule(1000);
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("x", "y");
        item.setChannel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
