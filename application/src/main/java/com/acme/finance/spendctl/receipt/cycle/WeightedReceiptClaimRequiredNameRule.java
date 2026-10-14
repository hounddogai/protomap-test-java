package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedReceiptClaimRequiredNameRule(String message) implements WeightedReceiptClaimRule {
    @Override
    public List<String> check(WeightedReceiptClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
