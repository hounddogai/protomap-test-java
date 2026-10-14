package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualBankStatementRollupRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ManualBankStatementRollupRequiredExternalRefRule rule = new ManualBankStatementRollupRequiredExternalRefRule("manual bank statement rollup needs an entry");
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
