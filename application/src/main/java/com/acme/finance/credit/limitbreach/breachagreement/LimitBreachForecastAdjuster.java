package com.acme.finance.credit.limitbreach.breachagreement;

/** One step of the limit breach forecast calculation. */
public interface LimitBreachForecastAdjuster {
    String describe();

    double adjust(LimitBreachForecast item, double value);
}
