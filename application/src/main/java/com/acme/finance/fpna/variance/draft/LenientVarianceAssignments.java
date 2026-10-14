package com.acme.finance.fpna.variance.draft;

public final class LenientVarianceAssignments {
    private LenientVarianceAssignments() {}

    /** Starts a lenient variance assignment in status new. */
    public static LenientVarianceAssignment newLenientVarianceAssignment(String code, String label) {
        return new LenientVarianceAssignment(code, label, 0, "", 0.0, "", "", LenientVarianceAssignmentStatus.NEW);
    }
}
