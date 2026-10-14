package com.acme.finance.regreport.submission.draft;

/** Where a manual submission record is in its life cycle. */
public enum ManualSubmissionRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualSubmissionRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
