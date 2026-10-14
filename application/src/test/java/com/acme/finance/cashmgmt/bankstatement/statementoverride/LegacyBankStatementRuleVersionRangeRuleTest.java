package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LegacyBankStatementRuleVersionRangeRule rule = new LegacyBankStatementRuleVersionRangeRule(16, 86400);
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
