package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentCycleRequiredCodeRule(String message) implements SeasonalCommitmentCycleRule {
    @Override
    public List<String> check(SeasonalCommitmentCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
