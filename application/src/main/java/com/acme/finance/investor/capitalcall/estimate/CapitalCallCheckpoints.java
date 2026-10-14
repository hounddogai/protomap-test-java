package com.acme.finance.investor.capitalcall.estimate;

public final class CapitalCallCheckpoints {
    private CapitalCallCheckpoints() {}

    /** Starts a capital call checkpoint in status created. */
    public static CapitalCallCheckpoint newCapitalCallCheckpoint(String code, String label) {
        return new CapitalCallCheckpoint(code, label, "", 0.0, false, CapitalCallCheckpointStatus.CREATED);
    }
}
