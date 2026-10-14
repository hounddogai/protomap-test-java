package com.acme.finance.credit.creditline.profile;

public final class WeightedCreditLineManifests {
    private WeightedCreditLineManifests() {}

    /** Starts a weighted credit line manifest in status requested. */
    public static WeightedCreditLineManifest newWeightedCreditLineManifest(String code, String title) {
        return new WeightedCreditLineManifest(
                code,
                title,
                "",
                false,
                "",
                0,
                WeightedCreditLineManifestStatus.REQUESTED);
    }
}
