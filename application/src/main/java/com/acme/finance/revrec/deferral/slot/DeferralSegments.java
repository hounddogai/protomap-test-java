package com.acme.finance.revrec.deferral.slot;

public final class DeferralSegments {
    private DeferralSegments() {}

    /** Starts a deferral segment in status proposed. */
    public static DeferralSegment newDeferralSegment(String code, String name) {
        return new DeferralSegment(code, name, 0.0, 0, 0, false, "", 0, 0.0, DeferralSegmentStatus.PROPOSED);
    }
}
