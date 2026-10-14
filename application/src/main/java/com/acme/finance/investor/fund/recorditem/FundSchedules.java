package com.acme.finance.investor.fund.recorditem;

public final class FundSchedules {
    private FundSchedules() {}

    /** Starts a fund schedule in status requested. */
    public static FundSchedule newFundSchedule(String code, String label) {
        return new FundSchedule(code, label, 0, "", "", FundScheduleStatus.REQUESTED);
    }
}
