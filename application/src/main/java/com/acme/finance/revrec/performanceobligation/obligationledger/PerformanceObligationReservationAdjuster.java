package com.acme.finance.revrec.performanceobligation.obligationledger;

/** One step of the performance obligation reservation calculation. */
public interface PerformanceObligationReservationAdjuster {
    String describe();

    double adjust(PerformanceObligationReservation item, double value);
}
