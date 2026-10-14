package com.acme.finance.cashmgmt.forecast.forecastreservation;

/** One step of the regional forecast reservation calculation. */
public interface RegionalForecastReservationStep {
    String describe();

    double adjust(RegionalForecastReservation item, double value);
}
