package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public record FundVarianceRequiredReviewerRule(String message) implements FundVarianceRule {
    @Override
    public List<String> check(FundVariance item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
