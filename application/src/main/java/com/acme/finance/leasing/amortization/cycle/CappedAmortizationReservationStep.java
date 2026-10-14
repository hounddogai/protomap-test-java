package com.acme.finance.leasing.amortization.cycle;

/** One step of the capped amortization reservation calculation. */
public interface CappedAmortizationReservationStep {
    String describe();

    double adjust(CappedAmortizationReservation item, double value);
}
