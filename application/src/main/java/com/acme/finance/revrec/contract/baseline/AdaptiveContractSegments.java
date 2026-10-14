package com.acme.finance.revrec.contract.baseline;

public final class AdaptiveContractSegments {
    private AdaptiveContractSegments() {}

    /** Starts a adaptive contract segment in status requested. */
    public static AdaptiveContractSegment newAdaptiveContractSegment(String code, String label) {
        return new AdaptiveContractSegment(
                code,
                label,
                0,
                "",
                0.0,
                0.0,
                0,
                "",
                false,
                0,
                AdaptiveContractSegmentStatus.REQUESTED);
    }
}
