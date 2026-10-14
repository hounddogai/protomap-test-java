package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public final class LegacyStatutoryReturnSnapshots {
    private LegacyStatutoryReturnSnapshots() {}

    /** Starts a legacy statutory return snapshot in status planned. */
    public static LegacyStatutoryReturnSnapshot newLegacyStatutoryReturnSnapshot(String code, String label) {
        return new LegacyStatutoryReturnSnapshot(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                0.0,
                false,
                0,
                false,
                "",
                LegacyStatutoryReturnSnapshotStatus.PLANNED);
    }
}
