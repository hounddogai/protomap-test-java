package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingExceptionRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WithholdingExceptionRequiredLabelRule rule = new WithholdingExceptionRequiredLabelRule("withholding exception needs a value");
        WithholdingException item = WithholdingExceptions.newWithholdingException("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
