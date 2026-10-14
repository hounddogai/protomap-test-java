package com.acme.finance.revrec.contract.score;

/** Where a lenient contract reservation is in its life cycle. */
public enum LenientContractReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientContractReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
