package com.acme.finance.taxops.withholding.reservation;

import java.util.List;

/** A rule a withholding reservation must pass. Check returns its problems, or none. */
public interface WithholdingReservationRule {
    List<String> check(WithholdingReservation item);
}
