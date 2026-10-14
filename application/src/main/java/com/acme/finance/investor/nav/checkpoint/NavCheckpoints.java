package com.acme.finance.investor.nav.checkpoint;

public final class NavCheckpoints {
    private NavCheckpoints() {}

    /** Starts a nav checkpoint in status planned. */
    public static NavCheckpoint newNavCheckpoint(String code, String label) {
        return new NavCheckpoint(code, label, 0, 0, 0.0, NavCheckpointStatus.PLANNED);
    }
}
