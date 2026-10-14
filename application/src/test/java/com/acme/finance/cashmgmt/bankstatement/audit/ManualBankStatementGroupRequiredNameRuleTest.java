package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualBankStatementGroupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualBankStatementGroupRequiredNameRule rule = new ManualBankStatementGroupRequiredNameRule("manual bank statement group needs this field");
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
