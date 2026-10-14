package com.acme.finance.investor.commitment.cycle;

public final class SeasonalCommitmentCycles {
    private SeasonalCommitmentCycles() {}

    /** Starts a seasonal commitment cycle in status new. */
    public static SeasonalCommitmentCycle newSeasonalCommitmentCycle(String code, String label) {
        return new SeasonalCommitmentCycle(code, label, "", "", "", 0, SeasonalCommitmentCycleStatus.NEW);
    }
}
