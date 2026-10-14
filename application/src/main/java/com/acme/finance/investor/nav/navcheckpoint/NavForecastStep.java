package com.acme.finance.investor.nav.navcheckpoint;

/** One step of the nav forecast calculation. */
public interface NavForecastStep {
    String describe();

    double adjust(NavForecast item, double value);
}
