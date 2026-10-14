package com.acme.finance.spendctl.approvalchain.estimate;

public record MinimumTieredApprovalChainEstimateAdjuster(
        double minimum) implements TieredApprovalChainEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredApprovalChainEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
