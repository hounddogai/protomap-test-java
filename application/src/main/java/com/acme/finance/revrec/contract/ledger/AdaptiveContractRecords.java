package com.acme.finance.revrec.contract.ledger;

public final class AdaptiveContractRecords {
    private AdaptiveContractRecords() {}

    /** Starts a adaptive contract record in status created. */
    public static AdaptiveContractRecord newAdaptiveContractRecord(String code, String name) {
        return new AdaptiveContractRecord(code, name, 0, 0.0, 0.0, 0.0, false, AdaptiveContractRecordStatus.CREATED);
    }
}
