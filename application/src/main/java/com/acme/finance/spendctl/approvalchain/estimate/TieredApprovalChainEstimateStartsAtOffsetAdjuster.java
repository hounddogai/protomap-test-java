package com.acme.finance.spendctl.approvalchain.estimate;

public record TieredApprovalChainEstimateStartsAtOffsetAdjuster(
        double weight) implements TieredApprovalChainEstimateModifier {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(TieredApprovalChainEstimate item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
