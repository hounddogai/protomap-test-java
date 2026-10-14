package com.acme.finance.taxops.taxreturn.policy;

public record MinimumSeasonalTaxReturnTemplateAdjuster(double minimum) implements SeasonalTaxReturnTemplateStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalTaxReturnTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
