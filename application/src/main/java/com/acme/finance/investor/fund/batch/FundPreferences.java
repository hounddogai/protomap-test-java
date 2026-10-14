package com.acme.finance.investor.fund.batch;

public final class FundPreferences {
    private FundPreferences() {}

    /** Starts a fund preference in status requested. */
    public static FundPreference newFundPreference(String code, String name) {
        return new FundPreference(code, name, false, "", "", 0.0, "", false, 0.0, FundPreferenceStatus.REQUESTED);
    }
}
