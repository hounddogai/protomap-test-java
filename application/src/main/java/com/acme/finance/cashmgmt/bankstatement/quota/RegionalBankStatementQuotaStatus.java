package com.acme.finance.cashmgmt.bankstatement.quota;

/** Where a regional bank statement quota is in its life cycle. */
public enum RegionalBankStatementQuotaStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalBankStatementQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
