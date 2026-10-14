package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalWithholdingThresholdRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        GlobalWithholdingThresholdRequiredLedgerCodeRule rule = new GlobalWithholdingThresholdRequiredLedgerCodeRule("global withholding threshold needs this field");
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
