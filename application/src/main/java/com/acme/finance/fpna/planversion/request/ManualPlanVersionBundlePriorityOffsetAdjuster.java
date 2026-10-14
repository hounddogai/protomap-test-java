package com.acme.finance.fpna.planversion.request;

public record ManualPlanVersionBundlePriorityOffsetAdjuster(double weight) implements ManualPlanVersionBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(ManualPlanVersionBundle item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
