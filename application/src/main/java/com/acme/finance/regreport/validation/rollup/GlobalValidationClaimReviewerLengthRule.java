package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalValidationClaimReviewerLengthRule(int maxLength) implements GlobalValidationClaimRule {
    @Override
    public List<String> check(GlobalValidationClaim item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
