package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;

/** A rule a adaptive collateral claim must pass. Check returns its problems, or none. */
public interface AdaptiveCollateralClaimRule {
    List<String> check(AdaptiveCollateralClaim item);
}
