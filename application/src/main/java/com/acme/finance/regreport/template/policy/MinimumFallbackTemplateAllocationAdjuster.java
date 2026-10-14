package com.acme.finance.regreport.template.policy;

public record MinimumFallbackTemplateAllocationAdjuster(double minimum) implements FallbackTemplateAllocationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackTemplateAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
