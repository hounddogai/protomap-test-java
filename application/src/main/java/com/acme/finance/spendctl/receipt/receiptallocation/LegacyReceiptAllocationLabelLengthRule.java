package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record LegacyReceiptAllocationLabelLengthRule(int maxLength) implements LegacyReceiptAllocationRule {
    @Override
    public List<String> check(LegacyReceiptAllocation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
