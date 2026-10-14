package com.acme.finance.investor.commitment.cycle;

public final class LenientCommitmentCycles {
    private LenientCommitmentCycles() {}

    /** Starts a lenient commitment cycle in status idle. */
    public static LenientCommitmentCycle newLenientCommitmentCycle(String code, String title) {
        return new LenientCommitmentCycle(
                code,
                title,
                "",
                false,
                "",
                "",
                0.0,
                "",
                "",
                "",
                LenientCommitmentCycleStatus.IDLE);
    }
}
