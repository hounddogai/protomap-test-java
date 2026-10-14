package com.acme.finance.investor.capitalcall.request;

/** One step of the seasonal capital call reservation calculation. */
public interface SeasonalCapitalCallReservationFactor {
    String describe();

    double adjust(SeasonalCapitalCallReservation item, double value);
}
