package com.acme.finance.regreport.statutoryreturn.variance;

/** Where a lenient statutory return agreement is in its life cycle. */
public enum LenientStatutoryReturnAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientStatutoryReturnAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
