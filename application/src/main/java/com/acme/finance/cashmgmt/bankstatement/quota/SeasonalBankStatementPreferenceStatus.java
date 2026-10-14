package com.acme.finance.cashmgmt.bankstatement.quota;

/** Where a seasonal bank statement preference is in its life cycle. */
public enum SeasonalBankStatementPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalBankStatementPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
