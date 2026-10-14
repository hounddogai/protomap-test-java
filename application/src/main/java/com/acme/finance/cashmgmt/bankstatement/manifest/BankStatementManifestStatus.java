package com.acme.finance.cashmgmt.bankstatement.manifest;

/** Where a bank statement manifest is in its life cycle. */
public enum BankStatementManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
