package com.acme.finance.credit.rating.adjustment;

public final class AdaptiveRatingAssignments {
    private AdaptiveRatingAssignments() {}

    /** Starts a adaptive rating assignment in status planned. */
    public static AdaptiveRatingAssignment newAdaptiveRatingAssignment(String code, String label) {
        return new AdaptiveRatingAssignment(
                code,
                label,
                false,
                false,
                0.0,
                0,
                0.0,
                0.0,
                0.0,
                AdaptiveRatingAssignmentStatus.PLANNED);
    }
}
