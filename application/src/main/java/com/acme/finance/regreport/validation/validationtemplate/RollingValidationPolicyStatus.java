package com.acme.finance.regreport.validation.validationtemplate;

/** Where a rolling validation policy is in its life cycle. */
public enum RollingValidationPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RollingValidationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
