package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record RenewalSummaryAttemptsRangeRule(int min, int max) implements RenewalSummaryRule {
    @Override
    public List<String> check(RenewalSummary item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
