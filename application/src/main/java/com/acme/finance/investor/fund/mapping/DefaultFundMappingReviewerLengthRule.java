package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record DefaultFundMappingReviewerLengthRule(int maxLength) implements DefaultFundMappingRule {
    @Override
    public List<String> check(DefaultFundMapping item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
