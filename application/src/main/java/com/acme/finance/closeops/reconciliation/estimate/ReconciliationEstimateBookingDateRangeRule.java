package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationEstimateBookingDateRangeRule(int min, int max) implements ReconciliationEstimateRule {
    @Override
    public List<String> check(ReconciliationEstimate item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
