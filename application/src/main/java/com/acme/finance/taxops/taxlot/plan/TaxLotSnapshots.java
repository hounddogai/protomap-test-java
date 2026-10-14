package com.acme.finance.taxops.taxlot.plan;

import java.util.HashMap;

public final class TaxLotSnapshots {
    private TaxLotSnapshots() {}

    /** Starts a tax lot snapshot in status idle. */
    public static TaxLotSnapshot newTaxLotSnapshot(String code, String name) {
        return new TaxLotSnapshot(
                code,
                name,
                "",
                "",
                "",
                new HashMap<>(),
                0.0,
                0,
                false,
                0.0,
                0.0,
                TaxLotSnapshotStatus.IDLE);
    }
}
