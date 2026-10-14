package com.acme.finance.investor.commitment.recorditem;

import java.util.HashMap;

public final class ManualCommitmentRecords {
    private ManualCommitmentRecords() {}

    /** Starts a manual commitment record in status proposed. */
    public static ManualCommitmentRecord newManualCommitmentRecord(String code, String label) {
        return new ManualCommitmentRecord(
                code,
                label,
                "",
                new HashMap<>(),
                "",
                0.0,
                0.0,
                ManualCommitmentRecordStatus.PROPOSED);
    }
}
