package com.acme.finance.revrec.contract.ledger;

/** Where a adaptive contract record is in its life cycle. */
public enum AdaptiveContractRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveContractRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
