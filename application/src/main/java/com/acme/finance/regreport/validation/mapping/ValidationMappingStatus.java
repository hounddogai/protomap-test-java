package com.acme.finance.regreport.validation.mapping;

/** Where a validation mapping is in its life cycle. */
public enum ValidationMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ValidationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
