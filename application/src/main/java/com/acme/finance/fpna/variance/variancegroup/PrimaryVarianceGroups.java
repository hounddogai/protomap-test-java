package com.acme.finance.fpna.variance.variancegroup;

public final class PrimaryVarianceGroups {
    private PrimaryVarianceGroups() {}

    /** Starts a primary variance group in status idle. */
    public static PrimaryVarianceGroup newPrimaryVarianceGroup(String code, String title) {
        return new PrimaryVarianceGroup(code, title, 0.0, "", "", 0, 0, "", "", PrimaryVarianceGroupStatus.IDLE);
    }
}
