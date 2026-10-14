package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public record FundVarianceReviewerLengthRule(int maxLength) implements FundVarianceRule {
    @Override
    public List<String> check(FundVariance item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
