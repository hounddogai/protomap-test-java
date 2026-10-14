package com.acme.finance.investor.capitalcall.request;

public final class SeasonalCapitalCallRequests {
    private SeasonalCapitalCallRequests() {}

    /** Starts a seasonal capital call request in status draft. */
    public static SeasonalCapitalCallRequest newSeasonalCapitalCallRequest(String code, String title) {
        return new SeasonalCapitalCallRequest(
                code,
                title,
                "",
                0.0,
                0,
                0.0,
                false,
                SeasonalCapitalCallRequestStatus.DRAFT);
    }
}
