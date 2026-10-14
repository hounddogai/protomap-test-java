package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record CommitmentClaimCeilingRangeRule(double min, double max) implements CommitmentClaimRule {
    @Override
    public List<String> check(CommitmentClaim item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
