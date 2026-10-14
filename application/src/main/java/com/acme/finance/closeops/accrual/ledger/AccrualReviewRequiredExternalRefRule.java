package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public record AccrualReviewRequiredExternalRefRule(String message) implements AccrualReviewRule {
    @Override
    public List<String> check(AccrualReview item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
