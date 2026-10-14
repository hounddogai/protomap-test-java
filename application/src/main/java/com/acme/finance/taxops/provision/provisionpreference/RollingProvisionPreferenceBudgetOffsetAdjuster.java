package com.acme.finance.taxops.provision.provisionpreference;

public record RollingProvisionPreferenceBudgetOffsetAdjuster(
        double weight) implements RollingProvisionPreferenceModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(RollingProvisionPreference item, double value) {
        return value + item.getBudget() * weight;
    }
}
