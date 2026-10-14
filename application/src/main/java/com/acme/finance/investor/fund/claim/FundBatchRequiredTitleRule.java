package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundBatchRequiredTitleRule(String message) implements FundBatchRule {
    @Override
    public List<String> check(FundBatch item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
