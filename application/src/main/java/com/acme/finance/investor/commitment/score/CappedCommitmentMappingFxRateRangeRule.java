package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CappedCommitmentMappingFxRateRangeRule(double min, double max) implements CappedCommitmentMappingRule {
    @Override
    public List<String> check(CappedCommitmentMapping item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
