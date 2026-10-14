package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record StrictAmortizationRecordRequiredReviewerRule(String message) implements StrictAmortizationRecordRule {
    @Override
    public List<String> check(StrictAmortizationRecord item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
