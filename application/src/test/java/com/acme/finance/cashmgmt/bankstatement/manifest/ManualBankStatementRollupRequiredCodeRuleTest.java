package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualBankStatementRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualBankStatementRollupRequiredCodeRule rule = new ManualBankStatementRollupRequiredCodeRule("manual bank statement rollup needs a value");
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
