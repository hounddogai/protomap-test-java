package com.acme.finance.revrec.contract.segment;

public final class LenientContractSegments {
    private LenientContractSegments() {}

    /** Starts a lenient contract segment in status planned. */
    public static LenientContractSegment newLenientContractSegment(String code, String title) {
        return new LenientContractSegment(code, title, false, 0.0, "", 0, 0, LenientContractSegmentStatus.PLANNED);
    }
}
