package com.acme.finance.taxops.withholding.checkpoint;

public final class WithholdingCheckpoints {
    private WithholdingCheckpoints() {}

    /** Starts a withholding checkpoint in status new. */
    public static WithholdingCheckpoint newWithholdingCheckpoint(String code, String name) {
        return new WithholdingCheckpoint(code, name, false, "", 0, 0.0, WithholdingCheckpointStatus.NEW);
    }
}
