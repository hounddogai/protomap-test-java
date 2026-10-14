package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record ValidationReviewRequiredSegmentRule(String message) implements ValidationReviewRule {
    @Override
    public List<String> check(ValidationReview item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
