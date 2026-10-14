package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record BatchedValidationReviewLabelLengthRule(int maxLength) implements BatchedValidationReviewRule {
    @Override
    public List<String> check(BatchedValidationReview item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
