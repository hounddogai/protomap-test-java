package com.acme.finance.credit.exposure.exposuresegment;

public final class ExposureAssignments {
    private ExposureAssignments() {}

    /** Starts a exposure assignment in status draft. */
    public static ExposureAssignment newExposureAssignment(String code, String label) {
        return new ExposureAssignment(code, label, "", 0.0, "", "", ExposureAssignmentStatus.DRAFT);
    }
}
