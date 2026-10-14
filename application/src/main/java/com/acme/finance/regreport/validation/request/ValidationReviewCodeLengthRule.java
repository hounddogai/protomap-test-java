package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record ValidationReviewCodeLengthRule(int maxLength) implements ValidationReviewRule {
    @Override
    public List<String> check(ValidationReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
