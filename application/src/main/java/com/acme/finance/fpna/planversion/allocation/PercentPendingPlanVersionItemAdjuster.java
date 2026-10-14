package com.acme.finance.fpna.planversion.allocation;

public record PercentPendingPlanVersionItemAdjuster(double percent) implements PendingPlanVersionItemAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingPlanVersionItem item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
