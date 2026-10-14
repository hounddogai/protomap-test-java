package com.acme.finance.regreport.submission.draft;

public final class WeightedSubmissionCycles {
    private WeightedSubmissionCycles() {}

    /** Starts a weighted submission cycle in status idle. */
    public static WeightedSubmissionCycle newWeightedSubmissionCycle(String code, String title) {
        return new WeightedSubmissionCycle(
                code,
                title,
                0,
                0.0,
                0.0,
                0,
                0,
                false,
                "",
                "",
                0,
                WeightedSubmissionCycleStatus.IDLE);
    }
}
