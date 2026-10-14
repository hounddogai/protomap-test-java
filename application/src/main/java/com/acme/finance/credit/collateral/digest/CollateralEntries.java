package com.acme.finance.credit.collateral.digest;

public final class CollateralEntries {
    private CollateralEntries() {}

    /** Starts a collateral entry in status proposed. */
    public static CollateralEntry newCollateralEntry(String code, String name) {
        return new CollateralEntry(code, name, 0.0, 0.0, false, 0, false, "", "", CollateralEntryStatus.PROPOSED);
    }
}
