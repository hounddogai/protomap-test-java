package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public record PendingReceiptAllocationRequiredTitleRule(String message) implements PendingReceiptAllocationRule {
    @Override
    public List<String> check(PendingReceiptAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
