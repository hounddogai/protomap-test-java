package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualBankStatementGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualBankStatementGroupRequiredCodeRule rule = new ManualBankStatementGroupRequiredCodeRule("manual bank statement group needs an entry");
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
