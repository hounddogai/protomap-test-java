package com.acme.finance.investor.fund.ledger;

import java.util.ArrayList;
import java.util.List;

public record FundReviewBatchSizeRangeRule(int min, int max) implements FundReviewRule {
    @Override
    public List<String> check(FundReview item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
