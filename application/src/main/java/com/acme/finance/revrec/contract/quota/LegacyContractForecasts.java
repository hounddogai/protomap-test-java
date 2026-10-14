package com.acme.finance.revrec.contract.quota;

public final class LegacyContractForecasts {
    private LegacyContractForecasts() {}

    /** Starts a legacy contract forecast in status proposed. */
    public static LegacyContractForecast newLegacyContractForecast(String code, String title) {
        return new LegacyContractForecast(code, title, "", false, 0, 0.0, LegacyContractForecastStatus.PROPOSED);
    }
}
