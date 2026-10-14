package com.acme.finance.regreport.template.manifest;

public record MinimumRegionalTemplateTierAdjuster(double minimum) implements RegionalTemplateTierAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalTemplateTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
