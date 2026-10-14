package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record CommitmentPreferenceRequiredSummaryRule(String message) implements CommitmentPreferenceRule {
    @Override
    public List<String> check(CommitmentPreference item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
