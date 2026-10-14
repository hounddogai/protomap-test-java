package com.acme.finance.regreport.statutoryreturn.digest;

/** One step of the statutory return forecast calculation. */
public interface StatutoryReturnForecastFactor {
    String describe();

    double adjust(StatutoryReturnForecast item, double value);
}
