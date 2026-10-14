package com.acme.finance.regreport.filing.window;

/** One step of the filing forecast calculation. */
public interface FilingForecastStep {
    String describe();

    double adjust(FilingForecast item, double value);
}
