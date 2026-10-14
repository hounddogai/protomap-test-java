package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalWithholdingCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalWithholdingCheckpointRequiredCodeRule rule = new GlobalWithholdingCheckpointRequiredCodeRule("global withholding checkpoint needs a value");
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
