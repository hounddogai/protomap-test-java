package com.acme.finance.credit.exposure.exposuresnapshot;

public final class RegionalExposureSnapshots {
    private RegionalExposureSnapshots() {}

    /** Starts a regional exposure snapshot in status open. */
    public static RegionalExposureSnapshot newRegionalExposureSnapshot(String code, String label) {
        return new RegionalExposureSnapshot(code, label, 0.0, "", 0.0, RegionalExposureSnapshotStatus.OPEN);
    }
}
