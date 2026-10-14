package com.acme.finance.regreport.statutoryreturn.entry;

public final class PrimaryStatutoryReturnBatches {
    private PrimaryStatutoryReturnBatches() {}

    /** Starts a primary statutory return batch in status planned. */
    public static PrimaryStatutoryReturnBatch newPrimaryStatutoryReturnBatch(String code, String name) {
        return new PrimaryStatutoryReturnBatch(
                code,
                name,
                0.0,
                "",
                0.0,
                0.0,
                0,
                "",
                0.0,
                "",
                0,
                PrimaryStatutoryReturnBatchStatus.PLANNED);
    }
}
