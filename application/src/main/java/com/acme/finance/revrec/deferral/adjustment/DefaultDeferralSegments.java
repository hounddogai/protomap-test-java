package com.acme.finance.revrec.deferral.adjustment;

public final class DefaultDeferralSegments {
    private DefaultDeferralSegments() {}

    /** Starts a default deferral segment in status planned. */
    public static DefaultDeferralSegment newDefaultDeferralSegment(String code, String title) {
        return new DefaultDeferralSegment(code, title, 0, 0, "", "", "", 0, 0.0, DefaultDeferralSegmentStatus.PLANNED);
    }
}
