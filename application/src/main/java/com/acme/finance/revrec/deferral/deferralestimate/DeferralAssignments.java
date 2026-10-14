package com.acme.finance.revrec.deferral.deferralestimate;

public final class DeferralAssignments {
    private DeferralAssignments() {}

    /** Starts a deferral assignment in status new. */
    public static DeferralAssignment newDeferralAssignment(String code, String label) {
        return new DeferralAssignment(code, label, "", "", 0, 0.0, "", DeferralAssignmentStatus.NEW);
    }
}
