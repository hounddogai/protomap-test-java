package com.acme.finance.credit.exposure.reservation;

import java.util.List;

/** A rule a exposure reservation must pass. Check returns its problems, or none. */
public interface ExposureReservationRule {
    List<String> check(ExposureReservation item);
}
