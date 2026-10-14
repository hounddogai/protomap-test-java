package com.acme.finance.closeops.accrual.accrualledger;

import java.util.Map;

public record TitleSeasonalAccrualAssignmentAdjuster(
        Map<String, Double> factors) implements SeasonalAccrualAssignmentModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalAccrualAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
