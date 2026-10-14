package com.acme.finance.spendctl.receipt.allocation;

import java.util.ArrayList;
import java.util.List;

public record ReceiptClaimRequiredTitleRule(String message) implements ReceiptClaimRule {
    @Override
    public List<String> check(ReceiptClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
