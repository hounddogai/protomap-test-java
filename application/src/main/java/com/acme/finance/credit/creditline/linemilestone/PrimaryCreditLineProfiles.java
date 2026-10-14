package com.acme.finance.credit.creditline.linemilestone;

import java.util.HashMap;

public final class PrimaryCreditLineProfiles {
    private PrimaryCreditLineProfiles() {}

    /** Starts a primary credit line profile in status created. */
    public static PrimaryCreditLineProfile newPrimaryCreditLineProfile(String code, String name) {
        return new PrimaryCreditLineProfile(
                code,
                name,
                0,
                "",
                "",
                "",
                new HashMap<>(),
                0.0,
                PrimaryCreditLineProfileStatus.CREATED);
    }
}
