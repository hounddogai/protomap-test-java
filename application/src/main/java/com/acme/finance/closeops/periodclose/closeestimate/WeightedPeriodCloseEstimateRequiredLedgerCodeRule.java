package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record WeightedPeriodCloseEstimateRequiredLedgerCodeRule(
        String message) implements WeightedPeriodCloseEstimateRule {
    @Override
    public List<String> check(WeightedPeriodCloseEstimate item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
