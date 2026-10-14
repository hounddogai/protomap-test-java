package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public record AccrualReviewTitleLengthRule(int maxLength) implements AccrualReviewRule {
    @Override
    public List<String> check(AccrualReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
