package com.acme.finance.investor.commitment.baseline;

import java.util.Map;

public record CountryCommitmentBudgetAdjuster(Map<String, Double> factors) implements CommitmentBudgetModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CommitmentBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
