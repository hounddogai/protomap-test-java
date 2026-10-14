package com.acme.finance.closeops.consolidation.reservation;

public record WeightedConsolidationEstimatePriorityOffsetAdjuster(
        double weight) implements WeightedConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(WeightedConsolidationEstimate item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
