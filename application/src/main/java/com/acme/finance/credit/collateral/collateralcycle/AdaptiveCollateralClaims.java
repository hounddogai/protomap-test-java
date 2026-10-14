package com.acme.finance.credit.collateral.collateralcycle;

import java.util.HashMap;

public final class AdaptiveCollateralClaims {
    private AdaptiveCollateralClaims() {}

    /** Starts a adaptive collateral claim in status idle. */
    public static AdaptiveCollateralClaim newAdaptiveCollateralClaim(String code, String title) {
        return new AdaptiveCollateralClaim(code, title, new HashMap<>(), "", 0, AdaptiveCollateralClaimStatus.IDLE);
    }
}
