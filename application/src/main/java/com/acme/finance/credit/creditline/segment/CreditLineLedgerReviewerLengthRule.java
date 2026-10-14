package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record CreditLineLedgerReviewerLengthRule(int maxLength) implements CreditLineLedgerRule {
    @Override
    public List<String> check(CreditLineLedger item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
