package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementAuditRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        BankStatementAuditRequiredChannelRule rule = new BankStatementAuditRequiredChannelRule("bank statement audit needs this field");
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
