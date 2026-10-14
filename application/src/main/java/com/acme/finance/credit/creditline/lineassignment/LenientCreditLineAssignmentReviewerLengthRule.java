package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineAssignmentReviewerLengthRule(int maxLength) implements LenientCreditLineAssignmentRule {
    @Override
    public List<String> check(LenientCreditLineAssignment item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
