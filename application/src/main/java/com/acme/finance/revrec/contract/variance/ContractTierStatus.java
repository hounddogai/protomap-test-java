package com.acme.finance.revrec.contract.variance;

/** Where a contract tier is in its life cycle. */
public enum ContractTierStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ContractTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
