package com.acme.finance.cashmgmt.forecast.reservation;

/** One step of the weighted forecast reservation calculation. */
public interface WeightedForecastReservationFactor {
    String describe();

    double adjust(WeightedForecastReservation item, double value);
}
