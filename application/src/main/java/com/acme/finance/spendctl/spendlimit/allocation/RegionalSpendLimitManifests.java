package com.acme.finance.spendctl.spendlimit.allocation;

public final class RegionalSpendLimitManifests {
    private RegionalSpendLimitManifests() {}

    /** Starts a regional spend limit manifest in status created. */
    public static RegionalSpendLimitManifest newRegionalSpendLimitManifest(String code, String name) {
        return new RegionalSpendLimitManifest(
                code,
                name,
                0.0,
                0.0,
                "",
                0.0,
                0,
                RegionalSpendLimitManifestStatus.CREATED);
    }
}
