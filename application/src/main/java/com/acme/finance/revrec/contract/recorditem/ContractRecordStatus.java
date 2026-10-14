package com.acme.finance.revrec.contract.recorditem;

/** Where a contract record is in its life cycle. */
public enum ContractRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ContractRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
