package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record RenewalReviewNotesLengthRule(int maxLength) implements RenewalReviewRule {
    @Override
    public List<String> check(RenewalReview item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
