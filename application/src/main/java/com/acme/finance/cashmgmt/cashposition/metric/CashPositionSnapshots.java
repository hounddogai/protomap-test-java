package com.acme.finance.cashmgmt.cashposition.metric;

public final class CashPositionSnapshots {
    private CashPositionSnapshots() {}

    /** Starts a cash position snapshot in status idle. */
    public static CashPositionSnapshot newCashPositionSnapshot(String code, String label) {
        return new CashPositionSnapshot(code, label, 0, "", 0, "", "", CashPositionSnapshotStatus.IDLE);
    }
}
