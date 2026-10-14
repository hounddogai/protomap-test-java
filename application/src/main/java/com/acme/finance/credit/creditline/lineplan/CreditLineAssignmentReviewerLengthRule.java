package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAssignmentReviewerLengthRule(int maxLength) implements CreditLineAssignmentRule {
    @Override
    public List<String> check(CreditLineAssignment item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
