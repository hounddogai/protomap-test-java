package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedFilingPlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedFilingPlanStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedFilingPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
