package com.acme.finance.taxops.withholding.ledger;

import java.util.Map;

public record TitleSeasonalWithholdingSnapshotAdjuster(
        Map<String, Double> factors) implements SeasonalWithholdingSnapshotStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalWithholdingSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
