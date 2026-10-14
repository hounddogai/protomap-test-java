package com.acme.finance.investor.capitalcall.calltier;

public final class CappedCapitalCallTiers {
    private CappedCapitalCallTiers() {}

    /** Starts a capped capital call tier in status created. */
    public static CappedCapitalCallTier newCappedCapitalCallTier(String code, String name) {
        return new CappedCapitalCallTier(code, name, 0, 0, "", "", 0.0, "", CappedCapitalCallTierStatus.CREATED);
    }
}
