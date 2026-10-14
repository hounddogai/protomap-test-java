package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public record CappedReceiptScoreRequiredRegionRule(String message) implements CappedReceiptScoreRule {
    @Override
    public List<String> check(CappedReceiptScore item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
