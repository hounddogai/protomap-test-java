package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingSnapshotInterestRateRangeRule(
        double min,
        double max) implements SeasonalWithholdingSnapshotRule {
    @Override
    public List<String> check(SeasonalWithholdingSnapshot item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
