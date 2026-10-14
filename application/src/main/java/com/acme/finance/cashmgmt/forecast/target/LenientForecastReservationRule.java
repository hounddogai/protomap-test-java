package com.acme.finance.cashmgmt.forecast.target;

import java.util.List;

/** A rule a lenient forecast reservation must pass. Check returns its problems, or none. */
public interface LenientForecastReservationRule {
    List<String> check(LenientForecastReservation item);
}
