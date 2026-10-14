package com.acme.finance.regreport.statutoryreturn.request;

/** One step of the legacy statutory return reservation calculation. */
public interface LegacyStatutoryReturnReservationFactor {
    String describe();

    double adjust(LegacyStatutoryReturnReservation item, double value);
}
