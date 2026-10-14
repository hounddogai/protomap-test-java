package com.acme.finance.fpna.headcountplan.tier;

public final class RegionalHeadcountPlanManifests {
    private RegionalHeadcountPlanManifests() {}

    /** Starts a regional headcount plan manifest in status draft. */
    public static RegionalHeadcountPlanManifest newRegionalHeadcountPlanManifest(String code, String title) {
        return new RegionalHeadcountPlanManifest(
                code,
                title,
                0,
                0.0,
                0.0,
                0,
                0,
                0.0,
                0,
                RegionalHeadcountPlanManifestStatus.DRAFT);
    }
}
