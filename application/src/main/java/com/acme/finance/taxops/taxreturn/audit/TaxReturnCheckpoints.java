package com.acme.finance.taxops.taxreturn.audit;

public final class TaxReturnCheckpoints {
    private TaxReturnCheckpoints() {}

    /** Starts a tax return checkpoint in status new. */
    public static TaxReturnCheckpoint newTaxReturnCheckpoint(String code, String name) {
        return new TaxReturnCheckpoint(code, name, 0.0, 0, 0, "", "", 0.0, TaxReturnCheckpointStatus.NEW);
    }
}
