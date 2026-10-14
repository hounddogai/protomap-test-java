package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.HashMap;

public final class RegionalStatutoryReturnTargets {
    private RegionalStatutoryReturnTargets() {}

    /** Starts a regional statutory return target in status draft. */
    public static RegionalStatutoryReturnTarget newRegionalStatutoryReturnTarget(String code, String label) {
        return new RegionalStatutoryReturnTarget(
                code,
                label,
                "",
                0.0,
                new HashMap<>(),
                RegionalStatutoryReturnTargetStatus.DRAFT);
    }
}
