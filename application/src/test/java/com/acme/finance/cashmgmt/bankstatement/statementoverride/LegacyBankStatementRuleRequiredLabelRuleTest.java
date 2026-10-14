package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyBankStatementRuleRequiredLabelRule rule = new LegacyBankStatementRuleRequiredLabelRule("legacy bank statement rule needs a value");
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
