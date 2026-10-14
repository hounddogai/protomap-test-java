package com.acme.finance.taxops.taxreturn.policy;

/** One step of the seasonal tax return template calculation. */
public interface SeasonalTaxReturnTemplateStep {
    String describe();

    double adjust(SeasonalTaxReturnTemplate item, double value);
}
