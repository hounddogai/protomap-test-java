package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredApprovalChainEstimateAdjuster(double step) implements TieredApprovalChainEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredApprovalChainEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
