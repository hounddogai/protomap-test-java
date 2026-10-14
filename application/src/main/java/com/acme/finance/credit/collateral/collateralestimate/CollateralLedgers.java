package com.acme.finance.credit.collateral.collateralestimate;

public final class CollateralLedgers {
    private CollateralLedgers() {}

    /** Starts a collateral ledger in status planned. */
    public static CollateralLedger newCollateralLedger(String code, String name) {
        return new CollateralLedger(code, name, false, 0.0, 0, CollateralLedgerStatus.PLANNED);
    }
}
