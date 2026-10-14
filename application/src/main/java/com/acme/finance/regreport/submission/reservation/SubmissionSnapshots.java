package com.acme.finance.regreport.submission.reservation;

public final class SubmissionSnapshots {
    private SubmissionSnapshots() {}

    /** Starts a submission snapshot in status planned. */
    public static SubmissionSnapshot newSubmissionSnapshot(String code, String name) {
        return new SubmissionSnapshot(code, name, "", "", "", 0, SubmissionSnapshotStatus.PLANNED);
    }
}
