package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;

/** A rule a weighted forecast reservation must pass. Check returns its problems, or none. */
public interface WeightedForecastReservationRule {
    List<String> check(WeightedForecastReservation item);
}
