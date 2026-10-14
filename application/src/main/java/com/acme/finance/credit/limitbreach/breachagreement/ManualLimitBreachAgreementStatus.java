package com.acme.finance.credit.limitbreach.breachagreement;

/** Where a manual limit breach agreement is in its life cycle. */
public enum ManualLimitBreachAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualLimitBreachAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
