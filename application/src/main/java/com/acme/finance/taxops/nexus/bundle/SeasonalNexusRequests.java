package com.acme.finance.taxops.nexus.bundle;

public final class SeasonalNexusRequests {
    private SeasonalNexusRequests() {}

    /** Starts a seasonal nexus request in status proposed. */
    public static SeasonalNexusRequest newSeasonalNexusRequest(String code, String title) {
        return new SeasonalNexusRequest(
                code,
                title,
                "",
                0.0,
                false,
                false,
                0,
                "",
                0.0,
                SeasonalNexusRequestStatus.PROPOSED);
    }
}
