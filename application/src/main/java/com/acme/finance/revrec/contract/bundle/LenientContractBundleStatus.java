package com.acme.finance.revrec.contract.bundle;

/** Where a lenient contract bundle is in its life cycle. */
public enum LenientContractBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientContractBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
