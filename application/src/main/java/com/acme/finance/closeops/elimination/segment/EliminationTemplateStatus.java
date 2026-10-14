package com.acme.finance.closeops.elimination.segment;

/** Where a elimination template is in its life cycle. */
public enum EliminationTemplateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    EliminationTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
