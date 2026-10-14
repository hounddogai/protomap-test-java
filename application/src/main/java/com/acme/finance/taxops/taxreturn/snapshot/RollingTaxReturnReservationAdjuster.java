package com.acme.finance.taxops.taxreturn.snapshot;

/** One step of the rolling tax return reservation calculation. */
public interface RollingTaxReturnReservationAdjuster {
    String describe();

    double adjust(RollingTaxReturnReservation item, double value);
}
