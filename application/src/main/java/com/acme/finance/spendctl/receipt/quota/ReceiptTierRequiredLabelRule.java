package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record ReceiptTierRequiredLabelRule(String message) implements ReceiptTierRule {
    @Override
    public List<String> check(ReceiptTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
