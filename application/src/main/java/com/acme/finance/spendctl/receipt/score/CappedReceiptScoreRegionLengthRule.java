package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public record CappedReceiptScoreRegionLengthRule(int maxLength) implements CappedReceiptScoreRule {
    @Override
    public List<String> check(CappedReceiptScore item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
