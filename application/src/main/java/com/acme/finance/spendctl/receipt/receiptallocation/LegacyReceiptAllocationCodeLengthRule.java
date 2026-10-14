package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record LegacyReceiptAllocationCodeLengthRule(int maxLength) implements LegacyReceiptAllocationRule {
    @Override
    public List<String> check(LegacyReceiptAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
