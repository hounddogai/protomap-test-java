package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReceiptTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DefaultReceiptTemplateRequiredLabelRule rule = new DefaultReceiptTemplateRequiredLabelRule("default receipt template needs a value");
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
