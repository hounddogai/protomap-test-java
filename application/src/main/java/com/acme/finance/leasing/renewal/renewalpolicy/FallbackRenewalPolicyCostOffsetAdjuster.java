package com.acme.finance.leasing.renewal.renewalpolicy;

public record FallbackRenewalPolicyCostOffsetAdjuster(double weight) implements FallbackRenewalPolicyStep {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(FallbackRenewalPolicy item, double value) {
        return value + item.getCost() * weight;
    }
}
