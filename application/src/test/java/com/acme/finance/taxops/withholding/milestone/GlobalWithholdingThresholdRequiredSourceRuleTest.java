package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalWithholdingThresholdRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        GlobalWithholdingThresholdRequiredSourceRule rule = new GlobalWithholdingThresholdRequiredSourceRule("global withholding threshold needs an entry");
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
