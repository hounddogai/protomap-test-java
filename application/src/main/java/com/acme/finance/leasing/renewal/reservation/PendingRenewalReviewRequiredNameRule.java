package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record PendingRenewalReviewRequiredNameRule(String message) implements PendingRenewalReviewRule {
    @Override
    public List<String> check(PendingRenewalReview item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
