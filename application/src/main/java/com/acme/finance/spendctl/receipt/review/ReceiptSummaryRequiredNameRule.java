package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record ReceiptSummaryRequiredNameRule(String message) implements ReceiptSummaryRule {
    @Override
    public List<String> check(ReceiptSummary item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
