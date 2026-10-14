package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingExceptionWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        WithholdingExceptionWeightRangeRule rule = new WithholdingExceptionWeightRangeRule(6.1, 3762.6);
        WithholdingException item = WithholdingExceptions.newWithholdingException("x", "y");
        item.setWeight(3764.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
