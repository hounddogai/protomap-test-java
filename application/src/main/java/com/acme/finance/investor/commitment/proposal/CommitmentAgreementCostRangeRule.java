package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAgreementCostRangeRule(double min, double max) implements CommitmentAgreementRule {
    @Override
    public List<String> check(CommitmentAgreement item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
