package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public record ForecastProposalRetriesRangeRule(int min, int max) implements ForecastProposalRule {
    @Override
    public List<String> check(ForecastProposal item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
