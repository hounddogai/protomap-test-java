package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalFilingAdjustmentTitleLengthRule rule = new GlobalFilingAdjustmentTitleLengthRule(86400);
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
