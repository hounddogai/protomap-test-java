package com.acme.finance.credit.creditline.checkpoint;

public final class CreditLineCheckpoints {
    private CreditLineCheckpoints() {}

    /** Starts a credit line checkpoint in status planned. */
    public static CreditLineCheckpoint newCreditLineCheckpoint(String code, String title) {
        return new CreditLineCheckpoint(
                code,
                title,
                "",
                0.0,
                0,
                "",
                0.0,
                0.0,
                0,
                "",
                "",
                CreditLineCheckpointStatus.PLANNED);
    }
}
