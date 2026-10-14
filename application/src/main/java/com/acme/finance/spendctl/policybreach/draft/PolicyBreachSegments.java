package com.acme.finance.spendctl.policybreach.draft;

public final class PolicyBreachSegments {
    private PolicyBreachSegments() {}

    /** Starts a policy breach segment in status planned. */
    public static PolicyBreachSegment newPolicyBreachSegment(String code, String label) {
        return new PolicyBreachSegment(code, label, "", 0, 0, PolicyBreachSegmentStatus.PLANNED);
    }
}
