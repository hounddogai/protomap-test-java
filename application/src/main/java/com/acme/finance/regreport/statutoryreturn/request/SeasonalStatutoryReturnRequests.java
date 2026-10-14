package com.acme.finance.regreport.statutoryreturn.request;

public final class SeasonalStatutoryReturnRequests {
    private SeasonalStatutoryReturnRequests() {}

    /** Starts a seasonal statutory return request in status proposed. */
    public static SeasonalStatutoryReturnRequest newSeasonalStatutoryReturnRequest(String code, String title) {
        return new SeasonalStatutoryReturnRequest(
                code,
                title,
                0.0,
                0,
                "",
                false,
                SeasonalStatutoryReturnRequestStatus.PROPOSED);
    }
}
