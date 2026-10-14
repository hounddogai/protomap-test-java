package com.acme.finance.credit.limitbreach.request;

/** Where a limit breach rule is in its life cycle. */
public enum LimitBreachRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
