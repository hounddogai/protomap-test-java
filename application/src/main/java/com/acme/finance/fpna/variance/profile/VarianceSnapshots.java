package com.acme.finance.fpna.variance.profile;

public final class VarianceSnapshots {
    private VarianceSnapshots() {}

    /** Starts a variance snapshot in status draft. */
    public static VarianceSnapshot newVarianceSnapshot(String code, String title) {
        return new VarianceSnapshot(code, title, 0, 0, "", 0, 0, 0.0, false, "", VarianceSnapshotStatus.DRAFT);
    }
}
