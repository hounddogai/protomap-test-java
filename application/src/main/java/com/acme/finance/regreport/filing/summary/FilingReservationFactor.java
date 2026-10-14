package com.acme.finance.regreport.filing.summary;

/** One step of the filing reservation calculation. */
public interface FilingReservationFactor {
    String describe();

    double adjust(FilingReservation item, double value);
}
