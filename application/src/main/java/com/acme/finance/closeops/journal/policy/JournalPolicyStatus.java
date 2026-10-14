package com.acme.finance.closeops.journal.policy;

/** Where a journal policy is in its life cycle. */
public enum JournalPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    JournalPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
