package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingThresholdRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        WithholdingThresholdRequiredCounterpartyRule rule = new WithholdingThresholdRequiredCounterpartyRule("withholding threshold needs this field");
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
