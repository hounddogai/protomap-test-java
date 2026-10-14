package com.acme.finance.cashmgmt.forecast.reservation;

/** One step of the global forecast reservation calculation. */
public interface GlobalForecastReservationAdjuster {
    String describe();

    double adjust(GlobalForecastReservation item, double value);
}
