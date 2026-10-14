package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseEstimateRequiredLedgerCodeRule(String message) implements PeriodCloseEstimateRule {
    @Override
    public List<String> check(PeriodCloseEstimate item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
