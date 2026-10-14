package com.acme.finance.leasing.amortization.baseline;

public final class AdaptiveAmortizationSegments {
    private AdaptiveAmortizationSegments() {}

    /** Starts a adaptive amortization segment in status requested. */
    public static AdaptiveAmortizationSegment newAdaptiveAmortizationSegment(String code, String title) {
        return new AdaptiveAmortizationSegment(code, title, 0.0, 0, 0, "", AdaptiveAmortizationSegmentStatus.REQUESTED);
    }
}
