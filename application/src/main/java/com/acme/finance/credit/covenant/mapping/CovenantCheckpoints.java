package com.acme.finance.credit.covenant.mapping;

public final class CovenantCheckpoints {
    private CovenantCheckpoints() {}

    /** Starts a covenant checkpoint in status open. */
    public static CovenantCheckpoint newCovenantCheckpoint(String code, String name) {
        return new CovenantCheckpoint(code, name, "", "", "", 0.0, 0, "", 0.0, CovenantCheckpointStatus.OPEN);
    }
}
