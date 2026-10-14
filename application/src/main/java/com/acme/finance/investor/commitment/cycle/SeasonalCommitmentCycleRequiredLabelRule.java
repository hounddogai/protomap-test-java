package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentCycleRequiredLabelRule(String message) implements SeasonalCommitmentCycleRule {
    @Override
    public List<String> check(SeasonalCommitmentCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
