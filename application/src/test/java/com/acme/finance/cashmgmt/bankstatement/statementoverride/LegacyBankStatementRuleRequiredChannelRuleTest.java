package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        LegacyBankStatementRuleRequiredChannelRule rule = new LegacyBankStatementRuleRequiredChannelRule("legacy bank statement rule needs this field");
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
