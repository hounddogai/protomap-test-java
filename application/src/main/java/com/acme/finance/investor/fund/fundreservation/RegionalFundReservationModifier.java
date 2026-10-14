package com.acme.finance.investor.fund.fundreservation;

/** One step of the regional fund reservation calculation. */
public interface RegionalFundReservationModifier {
    String describe();

    double adjust(RegionalFundReservation item, double value);
}
