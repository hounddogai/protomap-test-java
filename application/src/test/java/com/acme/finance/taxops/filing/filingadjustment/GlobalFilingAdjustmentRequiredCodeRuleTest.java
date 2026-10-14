package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalFilingAdjustmentRequiredCodeRule rule = new GlobalFilingAdjustmentRequiredCodeRule("global filing adjustment needs a value");
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
