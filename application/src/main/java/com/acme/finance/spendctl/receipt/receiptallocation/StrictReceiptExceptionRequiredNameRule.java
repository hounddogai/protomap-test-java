package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record StrictReceiptExceptionRequiredNameRule(String message) implements StrictReceiptExceptionRule {
    @Override
    public List<String> check(StrictReceiptException item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
