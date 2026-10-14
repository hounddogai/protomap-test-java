package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.List;

/** A rule a capped spend limit reservation must pass. Check returns its problems, or none. */
public interface CappedSpendLimitReservationRule {
    List<String> check(CappedSpendLimitReservation item);
}
