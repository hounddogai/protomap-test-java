package com.acme.finance.regreport.template.templatemanifest;

/** Where a batched template segment is in its life cycle. */
public enum BatchedTemplateSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedTemplateSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
