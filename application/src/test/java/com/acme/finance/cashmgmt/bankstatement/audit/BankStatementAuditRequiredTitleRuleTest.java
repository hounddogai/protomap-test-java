package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BankStatementAuditRequiredTitleRule rule = new BankStatementAuditRequiredTitleRule("bank statement audit needs an entry");
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
