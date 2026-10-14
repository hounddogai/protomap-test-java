package com.acme.finance.revrec.contract.quota;

/** Where a default contract group is in its life cycle. */
public enum DefaultContractGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultContractGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
