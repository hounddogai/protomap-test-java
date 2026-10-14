package com.acme.finance.fpna.variance.forecast;

import java.util.List;

/** A rule a variance reservation must pass. Check returns its problems, or none. */
public interface VarianceReservationRule {
    List<String> check(VarianceReservation item);
}
