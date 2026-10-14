package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReceiptTemplatePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        DefaultReceiptTemplatePhoneLengthRule rule = new DefaultReceiptTemplatePhoneLengthRule(1000);
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("x", "y");
        item.setPhone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
