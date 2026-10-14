package com.acme.finance.leasing.amortization.exception;

/** Where a weighted amortization exception is in its life cycle. */
public enum WeightedAmortizationExceptionStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedAmortizationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
