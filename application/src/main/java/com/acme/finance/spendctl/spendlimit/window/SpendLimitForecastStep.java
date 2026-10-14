package com.acme.finance.spendctl.spendlimit.window;

/** One step of the spend limit forecast calculation. */
public interface SpendLimitForecastStep {
    String describe();

    double adjust(SpendLimitForecast item, double value);
}
