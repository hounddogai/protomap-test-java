package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingEstimateCodeLengthRule rule = new WithholdingEstimateCodeLengthRule(16);
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
