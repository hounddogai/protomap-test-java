package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public record CappedReceiptScoreRequiredNameRule(String message) implements CappedReceiptScoreRule {
    @Override
    public List<String> check(CappedReceiptScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
