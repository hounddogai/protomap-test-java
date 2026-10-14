package com.acme.finance.taxops.taxlot.profile;

public final class TaxLotReservations {
    private TaxLotReservations() {}

    /** Starts a tax lot reservation in status idle. */
    public static TaxLotReservation newTaxLotReservation(String code, String title) {
        return new TaxLotReservation(code, title, "", 0.0, 0, 0, 0.0, TaxLotReservationStatus.IDLE);
    }
}
