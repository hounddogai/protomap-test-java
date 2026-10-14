package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;

public final class RegionalCollateralTargets {
    private RegionalCollateralTargets() {}

    /** Starts a regional collateral target in status new. */
    public static RegionalCollateralTarget newRegionalCollateralTarget(String code, String name) {
        return new RegionalCollateralTarget(
                code,
                name,
                "",
                false,
                "",
                new ArrayList<>(),
                0,
                RegionalCollateralTargetStatus.NEW);
    }
}
