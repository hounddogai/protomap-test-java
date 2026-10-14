package com.acme.finance.credit.collateral.threshold;

/** Where a global collateral ledger is in its life cycle. */
public enum GlobalCollateralLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalCollateralLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
