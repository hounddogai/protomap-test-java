package com.acme.finance.regreport.submission.cycle;

public final class GlobalSubmissionCycles {
    private GlobalSubmissionCycles() {}

    /** Starts a global submission cycle in status draft. */
    public static GlobalSubmissionCycle newGlobalSubmissionCycle(String code, String label) {
        return new GlobalSubmissionCycle(
                code,
                label,
                0.0,
                "",
                0.0,
                false,
                "",
                0,
                "",
                GlobalSubmissionCycleStatus.DRAFT);
    }
}
