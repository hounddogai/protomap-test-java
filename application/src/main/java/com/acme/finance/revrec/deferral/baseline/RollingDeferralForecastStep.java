package com.acme.finance.revrec.deferral.baseline;

/** One step of the rolling deferral forecast calculation. */
public interface RollingDeferralForecastStep {
    String describe();

    double adjust(RollingDeferralForecast item, double value);
}
