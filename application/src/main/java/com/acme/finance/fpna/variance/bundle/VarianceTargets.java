package com.acme.finance.fpna.variance.bundle;

public final class VarianceTargets {
    private VarianceTargets() {}

    /** Starts a variance target in status proposed. */
    public static VarianceTarget newVarianceTarget(String code, String title) {
        return new VarianceTarget(code, title, "", "", 0, 0, "", "", 0, "", VarianceTargetStatus.PROPOSED);
    }
}
