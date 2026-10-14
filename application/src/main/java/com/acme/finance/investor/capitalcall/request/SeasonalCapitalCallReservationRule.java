package com.acme.finance.investor.capitalcall.request;

import java.util.List;

/** A rule a seasonal capital call reservation must pass. Check returns its problems, or none. */
public interface SeasonalCapitalCallReservationRule {
    List<String> check(SeasonalCapitalCallReservation item);
}
