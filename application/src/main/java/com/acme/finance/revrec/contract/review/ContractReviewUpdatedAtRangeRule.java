package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public record ContractReviewUpdatedAtRangeRule(int min, int max) implements ContractReviewRule {
    @Override
    public List<String> check(ContractReview item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
