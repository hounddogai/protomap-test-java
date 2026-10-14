package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.List;

/** A rule a cash position reservation must pass. Check returns its problems, or none. */
public interface CashPositionReservationRule {
    List<String> check(CashPositionReservation item);
}
