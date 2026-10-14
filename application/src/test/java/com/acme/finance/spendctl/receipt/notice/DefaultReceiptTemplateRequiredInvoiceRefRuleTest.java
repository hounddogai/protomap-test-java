package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReceiptTemplateRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        DefaultReceiptTemplateRequiredInvoiceRefRule rule = new DefaultReceiptTemplateRequiredInvoiceRefRule("default receipt template needs this field");
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
