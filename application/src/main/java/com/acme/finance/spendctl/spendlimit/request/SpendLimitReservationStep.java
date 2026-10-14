package com.acme.finance.spendctl.spendlimit.request;

/** One step of the spend limit reservation calculation. */
public interface SpendLimitReservationStep {
    String describe();

    double adjust(SpendLimitReservation item, double value);
}
