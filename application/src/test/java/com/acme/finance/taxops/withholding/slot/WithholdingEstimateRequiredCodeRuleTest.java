package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingEstimateRequiredCodeRule rule = new WithholdingEstimateRequiredCodeRule("withholding estimate needs this field");
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
