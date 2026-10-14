package com.acme.finance.taxops.withholding.milestone;

public final class PrimaryWithholdingMilestones {
    private PrimaryWithholdingMilestones() {}

    /** Starts a primary withholding milestone in status planned. */
    public static PrimaryWithholdingMilestone newPrimaryWithholdingMilestone(String code, String label) {
        return new PrimaryWithholdingMilestone(
                code,
                label,
                "",
                0.0,
                "",
                0,
                "",
                0,
                "",
                PrimaryWithholdingMilestoneStatus.PLANNED);
    }
}
