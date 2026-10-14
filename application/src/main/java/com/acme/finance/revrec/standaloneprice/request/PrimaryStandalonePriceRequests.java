package com.acme.finance.revrec.standaloneprice.request;

public final class PrimaryStandalonePriceRequests {
    private PrimaryStandalonePriceRequests() {}

    /** Starts a primary standalone price request in status planned. */
    public static PrimaryStandalonePriceRequest newPrimaryStandalonePriceRequest(String code, String title) {
        return new PrimaryStandalonePriceRequest(code, title, 0, 0.0, "", PrimaryStandalonePriceRequestStatus.PLANNED);
    }
}
