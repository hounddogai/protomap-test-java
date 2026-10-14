package com.acme.finance.revrec.billing.metric;

public final class RegionalBillingSegments {
    private RegionalBillingSegments() {}

    /** Starts a regional billing segment in status planned. */
    public static RegionalBillingSegment newRegionalBillingSegment(String code, String title) {
        return new RegionalBillingSegment(code, title, "", "", 0, "", 0.0, RegionalBillingSegmentStatus.PLANNED);
    }
}
