package com.acme.finance.fpna.headcountplan.draft;

/** Where a fallback headcount plan draft is in its life cycle. */
public enum FallbackHeadcountPlanDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackHeadcountPlanDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
