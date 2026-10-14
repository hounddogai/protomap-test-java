package com.acme.finance.leasing.amortization.reservation;

/** One step of the weighted amortization reservation calculation. */
public interface WeightedAmortizationReservationAdjuster {
    String describe();

    double adjust(WeightedAmortizationReservation item, double value);
}
