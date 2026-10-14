package com.acme.finance.regreport.attestation.ledger;

/** Where a default attestation rule is in its life cycle. */
public enum DefaultAttestationRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DefaultAttestationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
