package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record ReceiptSummaryVisibleGuardRule(int limit) implements ReceiptSummaryRule {
    @Override
    public List<String> check(ReceiptSummary item) {
        if (item.isVisible() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while visible", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
