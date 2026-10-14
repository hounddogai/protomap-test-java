package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingThresholdRequiredCodeRule rule = new WithholdingThresholdRequiredCodeRule("withholding threshold needs this field");
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
