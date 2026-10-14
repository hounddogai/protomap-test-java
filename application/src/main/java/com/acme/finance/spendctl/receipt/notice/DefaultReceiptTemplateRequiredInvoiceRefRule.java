package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptTemplateRequiredInvoiceRefRule(String message) implements DefaultReceiptTemplateRule {
    @Override
    public List<String> check(DefaultReceiptTemplate item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
