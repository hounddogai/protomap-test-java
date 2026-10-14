package com.acme.finance.taxops.taxlot.request;

public final class TaxLotRequests {
    private TaxLotRequests() {}

    /** Starts a tax lot request in status requested. */
    public static TaxLotRequest newTaxLotRequest(String code, String name) {
        return new TaxLotRequest(code, name, 0, 0.0, 0.0, 0.0, 0, false, 0.0, TaxLotRequestStatus.REQUESTED);
    }
}
