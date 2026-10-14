package com.acme.finance.leasing.amortization.cycle;

/** One step of the amortization reservation calculation. */
public interface AmortizationReservationAdjuster {
    String describe();

    double adjust(AmortizationReservation item, double value);
}
