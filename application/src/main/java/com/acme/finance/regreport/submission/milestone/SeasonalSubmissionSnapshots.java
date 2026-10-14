package com.acme.finance.regreport.submission.milestone;

public final class SeasonalSubmissionSnapshots {
    private SeasonalSubmissionSnapshots() {}

    /** Starts a seasonal submission snapshot in status proposed. */
    public static SeasonalSubmissionSnapshot newSeasonalSubmissionSnapshot(String code, String name) {
        return new SeasonalSubmissionSnapshot(code, name, 0, "", 0, "", "", SeasonalSubmissionSnapshotStatus.PROPOSED);
    }
}
