package com.acme.finance.taxops.taxreturn.policy;

public record PercentSeasonalTaxReturnTemplateAdjuster(double percent) implements SeasonalTaxReturnTemplateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalTaxReturnTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
