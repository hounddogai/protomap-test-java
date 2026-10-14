package com.acme.finance.leasing.rightofuse.preference;

/** One step of the right of use forecast calculation. */
public interface RightOfUseForecastStep {
    String describe();

    double adjust(RightOfUseForecast item, double value);
}
