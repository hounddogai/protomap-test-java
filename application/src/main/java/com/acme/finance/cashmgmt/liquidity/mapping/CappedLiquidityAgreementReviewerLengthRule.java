package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityAgreementReviewerLengthRule(int maxLength) implements CappedLiquidityAgreementRule {
    @Override
    public List<String> check(CappedLiquidityAgreement item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
