package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** Where a legacy bank statement rule is in its life cycle. */
public enum LegacyBankStatementRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyBankStatementRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
