package com.acme.finance.spendctl.spendlimit.request;

import java.util.List;

/** A rule a spend limit reservation must pass. Check returns its problems, or none. */
public interface SpendLimitReservationRule {
    List<String> check(SpendLimitReservation item);
}
