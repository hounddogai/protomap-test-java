package com.acme.finance.revrec.deferral.mapping;

/** One step of the tiered deferral forecast calculation. */
public interface TieredDeferralForecastStep {
    String describe();

    double adjust(TieredDeferralForecast item, double value);
}
