package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record CollateralBatchReviewerLengthRule(int maxLength) implements CollateralBatchRule {
    @Override
    public List<String> check(CollateralBatch item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
