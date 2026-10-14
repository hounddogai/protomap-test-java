package com.acme.finance.investor.fund.summary;

/** One step of the fund reservation calculation. */
public interface FundReservationModifier {
    String describe();

    double adjust(FundReservation item, double value);
}
