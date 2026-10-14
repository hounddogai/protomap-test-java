package com.acme.finance.investor.capitalcall.request;

import java.util.List;

/** A rule a global capital call reservation must pass. Check returns its problems, or none. */
public interface GlobalCapitalCallReservationRule {
    List<String> check(GlobalCapitalCallReservation item);
}
