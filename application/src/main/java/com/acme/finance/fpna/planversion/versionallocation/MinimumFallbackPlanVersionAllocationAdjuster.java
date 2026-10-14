package com.acme.finance.fpna.planversion.versionallocation;

public record MinimumFallbackPlanVersionAllocationAdjuster(
        double minimum) implements FallbackPlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPlanVersionAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
