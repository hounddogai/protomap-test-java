package com.acme.finance.cashmgmt.cashposition.positionquota;

/** One step of the rolling cash position forecast calculation. */
public interface RollingCashPositionForecastAdjuster {
    String describe();

    double adjust(RollingCashPositionForecast item, double value);
}
