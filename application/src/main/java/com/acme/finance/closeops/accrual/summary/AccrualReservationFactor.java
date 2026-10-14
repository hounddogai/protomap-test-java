package com.acme.finance.closeops.accrual.summary;

/** One step of the accrual reservation calculation. */
public interface AccrualReservationFactor {
    String describe();

    double adjust(AccrualReservation item, double value);
}
