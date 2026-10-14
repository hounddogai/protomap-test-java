package com.acme.finance.taxops.withholding.reservation;

/** One step of the withholding reservation calculation. */
public interface WithholdingReservationModifier {
    String describe();

    double adjust(WithholdingReservation item, double value);
}
