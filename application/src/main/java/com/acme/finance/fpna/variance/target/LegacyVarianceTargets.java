package com.acme.finance.fpna.variance.target;

public final class LegacyVarianceTargets {
    private LegacyVarianceTargets() {}

    /** Starts a legacy variance target in status requested. */
    public static LegacyVarianceTarget newLegacyVarianceTarget(String code, String name) {
        return new LegacyVarianceTarget(code, name, "", 0, "", LegacyVarianceTargetStatus.REQUESTED);
    }
}
