package com.acme.finance.revrec.standaloneprice.digest;

public final class StandalonePriceSnapshots {
    private StandalonePriceSnapshots() {}

    /** Starts a standalone price snapshot in status requested. */
    public static StandalonePriceSnapshot newStandalonePriceSnapshot(String code, String label) {
        return new StandalonePriceSnapshot(code, label, "", 0.0, 0, 0.0, 0, StandalonePriceSnapshotStatus.REQUESTED);
    }
}
