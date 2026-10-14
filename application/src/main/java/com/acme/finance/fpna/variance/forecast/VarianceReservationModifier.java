package com.acme.finance.fpna.variance.forecast;

/** One step of the variance reservation calculation. */
public interface VarianceReservationModifier {
    String describe();

    double adjust(VarianceReservation item, double value);
}
