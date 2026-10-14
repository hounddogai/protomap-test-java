package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedConsolidationPlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements ConsolidationPlanStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ConsolidationPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
