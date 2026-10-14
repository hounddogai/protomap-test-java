package com.acme.finance.taxops.filing.segment;

import java.util.HashMap;

public final class FilingProfiles {
    private FilingProfiles() {}

    /** Starts a filing profile in status new. */
    public static FilingProfile newFilingProfile(String code, String title) {
        return new FilingProfile(
                code,
                title,
                "",
                0,
                0,
                0,
                false,
                0.0,
                new HashMap<>(),
                0.0,
                0.0,
                FilingProfileStatus.NEW);
    }
}
