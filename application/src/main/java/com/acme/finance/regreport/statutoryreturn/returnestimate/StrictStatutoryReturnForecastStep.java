package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** One step of the strict statutory return forecast calculation. */
public interface StrictStatutoryReturnForecastStep {
    String describe();

    double adjust(StrictStatutoryReturnForecast item, double value);
}
