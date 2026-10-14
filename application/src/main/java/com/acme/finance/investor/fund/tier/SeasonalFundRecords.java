package com.acme.finance.investor.fund.tier;

public final class SeasonalFundRecords {
    private SeasonalFundRecords() {}

    /** Starts a seasonal fund record in status created. */
    public static SeasonalFundRecord newSeasonalFundRecord(String code, String title) {
        return new SeasonalFundRecord(
                code,
                title,
                false,
                "",
                0.0,
                0,
                0.0,
                "",
                0.0,
                0.0,
                SeasonalFundRecordStatus.CREATED);
    }
}
