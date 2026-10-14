package com.acme.finance.revrec.contract.recorditem;

/** Where a contract allocation is in its life cycle. */
public enum ContractAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ContractAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
