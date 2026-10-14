package com.acme.finance.investor.capitalcall.tier;

public final class CapitalCallTiers {
    private CapitalCallTiers() {}

    /** Starts a capital call tier in status planned. */
    public static CapitalCallTier newCapitalCallTier(String code, String title) {
        return new CapitalCallTier(code, title, 0.0, "", "", 0.0, 0.0, CapitalCallTierStatus.PLANNED);
    }
}
