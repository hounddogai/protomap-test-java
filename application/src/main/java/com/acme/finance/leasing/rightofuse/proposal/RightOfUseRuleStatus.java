package com.acme.finance.leasing.rightofuse.proposal;

/** Where a right of use rule is in its life cycle. */
public enum RightOfUseRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RightOfUseRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
