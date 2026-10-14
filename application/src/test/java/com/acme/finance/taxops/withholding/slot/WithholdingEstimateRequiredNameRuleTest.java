package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingEstimateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WithholdingEstimateRequiredNameRule rule = new WithholdingEstimateRequiredNameRule("withholding estimate needs a value");
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
