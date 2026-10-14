package com.acme.finance.regreport.validation.validationmapping;

/** Where a scheduled validation mapping is in its life cycle. */
public enum ScheduledValidationMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledValidationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
