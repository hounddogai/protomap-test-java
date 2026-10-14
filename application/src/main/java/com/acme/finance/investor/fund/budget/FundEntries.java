package com.acme.finance.investor.fund.budget;

public final class FundEntries {
    private FundEntries() {}

    /** Starts a fund entry in status planned. */
    public static FundEntry newFundEntry(String code, String name) {
        return new FundEntry(code, name, "", 0.0, 0, 0, "", 0, "", "", FundEntryStatus.PLANNED);
    }
}
