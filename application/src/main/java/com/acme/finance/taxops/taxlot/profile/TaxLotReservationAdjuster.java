package com.acme.finance.taxops.taxlot.profile;

/** One step of the tax lot reservation calculation. */
public interface TaxLotReservationAdjuster {
    String describe();

    double adjust(TaxLotReservation item, double value);
}
