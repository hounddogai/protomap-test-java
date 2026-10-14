package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualBankStatementRollupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualBankStatementRollupNameLengthRule rule = new ManualBankStatementRollupNameLengthRule(64);
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
