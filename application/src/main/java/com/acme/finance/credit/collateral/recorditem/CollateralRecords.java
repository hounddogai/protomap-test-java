package com.acme.finance.credit.collateral.recorditem;

public final class CollateralRecords {
    private CollateralRecords() {}

    /** Starts a collateral record in status open. */
    public static CollateralRecord newCollateralRecord(String code, String label) {
        return new CollateralRecord(code, label, 0, "", "", false, CollateralRecordStatus.OPEN);
    }
}
