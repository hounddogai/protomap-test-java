package com.acme.finance.regreport.template.policy;

public record PercentFallbackTemplateAllocationAdjuster(double percent) implements FallbackTemplateAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackTemplateAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
