package com.acme.finance.investor.fund.assignment;

public final class FundSlots {
    private FundSlots() {}

    /** Starts a fund slot in status proposed. */
    public static FundSlot newFundSlot(String code, String name) {
        return new FundSlot(code, name, 0, "", 0, FundSlotStatus.PROPOSED);
    }
}
