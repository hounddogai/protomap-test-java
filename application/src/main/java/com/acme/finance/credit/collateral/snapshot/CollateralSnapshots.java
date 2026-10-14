package com.acme.finance.credit.collateral.snapshot;

public final class CollateralSnapshots {
    private CollateralSnapshots() {}

    /** Starts a collateral snapshot in status planned. */
    public static CollateralSnapshot newCollateralSnapshot(String code, String label) {
        return new CollateralSnapshot(code, label, "", 0, "", "", 0.0, false, 0, 0, CollateralSnapshotStatus.PLANNED);
    }
}
