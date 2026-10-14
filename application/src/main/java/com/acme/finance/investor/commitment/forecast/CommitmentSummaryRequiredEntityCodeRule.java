package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public record CommitmentSummaryRequiredEntityCodeRule(String message) implements CommitmentSummaryRule {
    @Override
    public List<String> check(CommitmentSummary item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
