package com.acme.finance.regreport.statutoryreturn.claim;

public final class StatutoryReturnCheckpoints {
    private StatutoryReturnCheckpoints() {}

    /** Starts a statutory return checkpoint in status idle. */
    public static StatutoryReturnCheckpoint newStatutoryReturnCheckpoint(String code, String name) {
        return new StatutoryReturnCheckpoint(
                code,
                name,
                "",
                "",
                "",
                0.0,
                0.0,
                0,
                0.0,
                0,
                StatutoryReturnCheckpointStatus.IDLE);
    }
}
