package com.acme.finance.fpna.allocation.preference;

public final class LenientAllocationEstimates {
    private LenientAllocationEstimates() {}

    /** Starts a lenient allocation estimate in status planned. */
    public static LenientAllocationEstimate newLenientAllocationEstimate(String code, String label) {
        return new LenientAllocationEstimate(code, label, 0, false, 0.0, 0.0, LenientAllocationEstimateStatus.PLANNED);
    }
}
