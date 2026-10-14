package com.acme.finance.credit.exposure.reservation;

/** One step of the exposure reservation calculation. */
public interface ExposureReservationFactor {
    String describe();

    double adjust(ExposureReservation item, double value);
}
