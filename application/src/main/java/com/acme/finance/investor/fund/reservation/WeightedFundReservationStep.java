package com.acme.finance.investor.fund.reservation;

/** One step of the weighted fund reservation calculation. */
public interface WeightedFundReservationStep {
    String describe();

    double adjust(WeightedFundReservation item, double value);
}
