package com.acme.finance.cashmgmt.forecast.summary;

import java.util.List;

/** A rule a forecast reservation must pass. Check returns its problems, or none. */
public interface ForecastReservationRule {
    List<String> check(ForecastReservation item);
}
