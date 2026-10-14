package com.acme.finance.regreport.attestation.attestationclaim;

/** Where a regional attestation notice is in its life cycle. */
public enum RegionalAttestationNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalAttestationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
