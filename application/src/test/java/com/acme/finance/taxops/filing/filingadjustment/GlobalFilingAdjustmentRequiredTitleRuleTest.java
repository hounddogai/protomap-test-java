package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalFilingAdjustmentRequiredTitleRule rule = new GlobalFilingAdjustmentRequiredTitleRule("global filing adjustment needs an entry");
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
