package com.acme.finance.fpna.driver.driverrule;

/** Where a weighted driver rule is in its life cycle. */
public enum WeightedDriverRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedDriverRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
