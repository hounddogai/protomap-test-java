package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record LegacyReceiptAllocationRequiredLabelRule(String message) implements LegacyReceiptAllocationRule {
    @Override
    public List<String> check(LegacyReceiptAllocation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
