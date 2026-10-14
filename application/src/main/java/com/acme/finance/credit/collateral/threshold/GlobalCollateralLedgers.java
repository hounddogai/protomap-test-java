package com.acme.finance.credit.collateral.threshold;

public final class GlobalCollateralLedgers {
    private GlobalCollateralLedgers() {}

    /** Starts a global collateral ledger in status proposed. */
    public static GlobalCollateralLedger newGlobalCollateralLedger(String code, String name) {
        return new GlobalCollateralLedger(
                code,
                name,
                0,
                false,
                "",
                "",
                0,
                "",
                0.0,
                0,
                GlobalCollateralLedgerStatus.PROPOSED);
    }
}
