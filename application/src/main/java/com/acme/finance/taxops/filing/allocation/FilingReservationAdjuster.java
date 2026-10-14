package com.acme.finance.taxops.filing.allocation;

/** One step of the filing reservation calculation. */
public interface FilingReservationAdjuster {
    String describe();

    double adjust(FilingReservation item, double value);
}
