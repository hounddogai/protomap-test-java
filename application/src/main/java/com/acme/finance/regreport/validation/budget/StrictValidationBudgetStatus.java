package com.acme.finance.regreport.validation.budget;

/** Where a strict validation budget is in its life cycle. */
public enum StrictValidationBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictValidationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
