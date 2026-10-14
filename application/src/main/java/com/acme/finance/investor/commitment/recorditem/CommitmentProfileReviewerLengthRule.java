package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CommitmentProfileReviewerLengthRule(int maxLength) implements CommitmentProfileRule {
    @Override
    public List<String> check(CommitmentProfile item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
