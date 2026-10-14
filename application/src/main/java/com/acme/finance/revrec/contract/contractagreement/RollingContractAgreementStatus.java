package com.acme.finance.revrec.contract.contractagreement;

/** Where a rolling contract agreement is in its life cycle. */
public enum RollingContractAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingContractAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
