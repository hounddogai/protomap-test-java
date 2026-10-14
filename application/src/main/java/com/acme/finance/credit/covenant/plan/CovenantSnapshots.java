package com.acme.finance.credit.covenant.plan;

public final class CovenantSnapshots {
    private CovenantSnapshots() {}

    /** Starts a covenant snapshot in status new. */
    public static CovenantSnapshot newCovenantSnapshot(String code, String label) {
        return new CovenantSnapshot(code, label, false, 0.0, false, 0, 0.0, CovenantSnapshotStatus.NEW);
    }
}
