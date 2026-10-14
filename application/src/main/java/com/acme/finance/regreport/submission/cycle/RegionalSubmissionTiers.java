package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;

public final class RegionalSubmissionTiers {
    private RegionalSubmissionTiers() {}

    /** Starts a regional submission tier in status proposed. */
    public static RegionalSubmissionTier newRegionalSubmissionTier(String code, String title) {
        return new RegionalSubmissionTier(
                code,
                title,
                "",
                0,
                new ArrayList<>(),
                "",
                0.0,
                0,
                "",
                0.0,
                "",
                RegionalSubmissionTierStatus.PROPOSED);
    }
}
