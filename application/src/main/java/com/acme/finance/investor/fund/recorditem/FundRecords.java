package com.acme.finance.investor.fund.recorditem;

public final class FundRecords {
    private FundRecords() {}

    /** Starts a fund record in status idle. */
    public static FundRecord newFundRecord(String code, String title) {
        return new FundRecord(code, title, 0.0, 0.0, 0.0, "", 0.0, 0, 0, "", FundRecordStatus.IDLE);
    }
}
