package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReceiptTemplateWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        DefaultReceiptTemplateWindowDaysRangeRule rule = new DefaultReceiptTemplateWindowDaysRangeRule(64, 1000);
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
