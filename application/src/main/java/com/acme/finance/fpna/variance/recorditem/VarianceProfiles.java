package com.acme.finance.fpna.variance.recorditem;

public final class VarianceProfiles {
    private VarianceProfiles() {}

    /** Starts a variance profile in status open. */
    public static VarianceProfile newVarianceProfile(String code, String name) {
        return new VarianceProfile(code, name, "", 0.0, 0.0, false, "", 0.0, 0, VarianceProfileStatus.OPEN);
    }
}
