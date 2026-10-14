package com.acme.finance.revrec.standaloneprice.draft;

import java.util.HashMap;

public final class RollingStandalonePriceGroups {
    private RollingStandalonePriceGroups() {}

    /** Starts a rolling standalone price group in status requested. */
    public static RollingStandalonePriceGroup newRollingStandalonePriceGroup(String code, String title) {
        return new RollingStandalonePriceGroup(
                code,
                title,
                false,
                0,
                new HashMap<>(),
                "",
                0,
                "",
                0.0,
                0,
                RollingStandalonePriceGroupStatus.REQUESTED);
    }
}
