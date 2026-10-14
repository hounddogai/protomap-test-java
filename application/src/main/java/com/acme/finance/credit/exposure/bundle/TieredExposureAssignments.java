package com.acme.finance.credit.exposure.bundle;

public final class TieredExposureAssignments {
    private TieredExposureAssignments() {}

    /** Starts a tiered exposure assignment in status planned. */
    public static TieredExposureAssignment newTieredExposureAssignment(String code, String title) {
        return new TieredExposureAssignment(code, title, 0, 0.0, 0, "", "", TieredExposureAssignmentStatus.PLANNED);
    }
}
