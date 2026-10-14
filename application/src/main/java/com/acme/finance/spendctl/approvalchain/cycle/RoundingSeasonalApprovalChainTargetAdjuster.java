package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalApprovalChainTargetAdjuster(double step) implements SeasonalApprovalChainTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalApprovalChainTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
