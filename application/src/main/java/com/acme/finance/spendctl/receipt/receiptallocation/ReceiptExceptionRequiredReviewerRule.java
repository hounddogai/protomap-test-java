package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record ReceiptExceptionRequiredReviewerRule(String message) implements ReceiptExceptionRule {
    @Override
    public List<String> check(ReceiptException item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
