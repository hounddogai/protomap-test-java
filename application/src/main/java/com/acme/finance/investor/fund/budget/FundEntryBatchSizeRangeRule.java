package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundEntryBatchSizeRangeRule(int min, int max) implements FundEntryRule {
    @Override
    public List<String> check(FundEntry item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
