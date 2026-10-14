package com.acme.finance.investor.commitment.cycle;

import java.util.HashMap;

public final class PrimaryCommitmentSchedules {
    private PrimaryCommitmentSchedules() {}

    /** Starts a primary commitment schedule in status planned. */
    public static PrimaryCommitmentSchedule newPrimaryCommitmentSchedule(String code, String label) {
        return new PrimaryCommitmentSchedule(
                code,
                label,
                new HashMap<>(),
                "",
                "",
                0.0,
                "",
                0,
                PrimaryCommitmentScheduleStatus.PLANNED);
    }
}
