package com.acme.finance.cashmgmt.forecast.target;

/** One step of the lenient forecast reservation calculation. */
public interface LenientForecastReservationModifier {
    String describe();

    double adjust(LenientForecastReservation item, double value);
}
