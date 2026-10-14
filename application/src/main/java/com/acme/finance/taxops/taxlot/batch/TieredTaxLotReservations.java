package com.acme.finance.taxops.taxlot.batch;

public final class TieredTaxLotReservations {
    private TieredTaxLotReservations() {}

    /** Starts a tiered tax lot reservation in status open. */
    public static TieredTaxLotReservation newTieredTaxLotReservation(String code, String title) {
        return new TieredTaxLotReservation(code, title, 0.0, 0, 0.0, 0, 0.0, TieredTaxLotReservationStatus.OPEN);
    }
}
