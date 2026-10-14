package com.acme.finance.revrec.deferral.estimate;

/** One step of the deferral forecast calculation. */
public interface DeferralForecastAdjuster {
    String describe();

    double adjust(DeferralForecast item, double value);
}
