package com.acme.finance.taxops.taxreturn.batch;

public final class CappedTaxReturnCheckpoints {
    private CappedTaxReturnCheckpoints() {}

    /** Starts a capped tax return checkpoint in status planned. */
    public static CappedTaxReturnCheckpoint newCappedTaxReturnCheckpoint(String code, String name) {
        return new CappedTaxReturnCheckpoint(code, name, 0, 0.0, 0, CappedTaxReturnCheckpointStatus.PLANNED);
    }
}
