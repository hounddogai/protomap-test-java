package com.acme.finance.investor.fund.proposal;

public final class GlobalFundSlots {
    private GlobalFundSlots() {}

    /** Starts a global fund slot in status new. */
    public static GlobalFundSlot newGlobalFundSlot(String code, String label) {
        return new GlobalFundSlot(code, label, 0, 0.0, "", "", "", 0.0, "", GlobalFundSlotStatus.NEW);
    }
}
