package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyBankStatementPolicyLabelLengthRule rule = new LegacyBankStatementPolicyLabelLengthRule(120);
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
