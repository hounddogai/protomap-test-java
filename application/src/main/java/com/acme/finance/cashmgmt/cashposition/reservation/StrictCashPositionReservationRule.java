package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.List;

/** A rule a strict cash position reservation must pass. Check returns its problems, or none. */
public interface StrictCashPositionReservationRule {
    List<String> check(StrictCashPositionReservation item);
}
