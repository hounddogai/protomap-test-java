package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalWithholdingThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalWithholdingThresholdRequiredCodeRule rule = new GlobalWithholdingThresholdRequiredCodeRule("global withholding threshold needs a value");
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
