package com.acme.finance.spendctl.policybreach.plan;

public final class RollingPolicyBreachSegments {
    private RollingPolicyBreachSegments() {}

    /** Starts a rolling policy breach segment in status open. */
    public static RollingPolicyBreachSegment newRollingPolicyBreachSegment(String code, String label) {
        return new RollingPolicyBreachSegment(code, label, "", 0, "", "", "", RollingPolicyBreachSegmentStatus.OPEN);
    }
}
