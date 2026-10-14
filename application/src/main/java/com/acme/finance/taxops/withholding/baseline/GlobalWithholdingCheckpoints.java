package com.acme.finance.taxops.withholding.baseline;

public final class GlobalWithholdingCheckpoints {
    private GlobalWithholdingCheckpoints() {}

    /** Starts a global withholding checkpoint in status proposed. */
    public static GlobalWithholdingCheckpoint newGlobalWithholdingCheckpoint(String code, String title) {
        return new GlobalWithholdingCheckpoint(
                code,
                title,
                0,
                0.0,
                false,
                "",
                GlobalWithholdingCheckpointStatus.PROPOSED);
    }
}
