package com.acme.finance.revrec.contract.contractagreement;

/** Where a contract preference is in its life cycle. */
public enum ContractPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ContractPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
