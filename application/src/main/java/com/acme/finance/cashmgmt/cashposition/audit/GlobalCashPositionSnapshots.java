package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;

public final class GlobalCashPositionSnapshots {
    private GlobalCashPositionSnapshots() {}

    /** Starts a global cash position snapshot in status idle. */
    public static GlobalCashPositionSnapshot newGlobalCashPositionSnapshot(String code, String name) {
        return new GlobalCashPositionSnapshot(
                code,
                name,
                new ArrayList<>(),
                "",
                false,
                0.0,
                GlobalCashPositionSnapshotStatus.IDLE);
    }
}
