package com.acme.finance.investor.distribution.profile;

import java.util.HashMap;

public final class GlobalDistributionProfiles {
    private GlobalDistributionProfiles() {}

    /** Starts a global distribution profile in status created. */
    public static GlobalDistributionProfile newGlobalDistributionProfile(String code, String title) {
        return new GlobalDistributionProfile(
                code,
                title,
                0,
                "",
                new HashMap<>(),
                GlobalDistributionProfileStatus.CREATED);
    }
}
