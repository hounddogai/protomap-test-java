package com.acme.finance.revrec.standaloneprice.metric;

public final class StandalonePriceRequests {
    private StandalonePriceRequests() {}

    /** Starts a standalone price request in status idle. */
    public static StandalonePriceRequest newStandalonePriceRequest(String code, String label) {
        return new StandalonePriceRequest(code, label, "", 0, "", 0, StandalonePriceRequestStatus.IDLE);
    }
}
