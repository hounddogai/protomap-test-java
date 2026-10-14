package com.acme.finance.leasing.rightofuse.allocation;

public final class WeightedRightOfUseDrafts {
    private WeightedRightOfUseDrafts() {}

    /** Starts a weighted right of use draft in status draft. */
    public static WeightedRightOfUseDraft newWeightedRightOfUseDraft(String code, String label) {
        return new WeightedRightOfUseDraft(
                code,
                label,
                0.0,
                "",
                "",
                false,
                0.0,
                0,
                0.0,
                0,
                WeightedRightOfUseDraftStatus.DRAFT);
    }
}
