package com.acme.finance.taxops.nexus.template;

public record MinimumPendingNexusTemplateAdjuster(double minimum) implements PendingNexusTemplateStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingNexusTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
