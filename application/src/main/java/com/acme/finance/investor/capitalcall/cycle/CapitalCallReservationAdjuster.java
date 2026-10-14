package com.acme.finance.investor.capitalcall.cycle;

/** One step of the capital call reservation calculation. */
public interface CapitalCallReservationAdjuster {
    String describe();

    double adjust(CapitalCallReservation item, double value);
}
