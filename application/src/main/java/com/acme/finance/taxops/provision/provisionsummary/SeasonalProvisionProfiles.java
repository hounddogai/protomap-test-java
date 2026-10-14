package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;

public final class SeasonalProvisionProfiles {
    private SeasonalProvisionProfiles() {}

    /** Starts a seasonal provision profile in status created. */
    public static SeasonalProvisionProfile newSeasonalProvisionProfile(String code, String label) {
        return new SeasonalProvisionProfile(
                code,
                label,
                "",
                0.0,
                new ArrayList<>(),
                0.0,
                "",
                0,
                0.0,
                SeasonalProvisionProfileStatus.CREATED);
    }
}
