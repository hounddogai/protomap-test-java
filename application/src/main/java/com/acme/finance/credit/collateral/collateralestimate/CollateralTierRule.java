package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;

/** A rule a collateral tier must pass. Check returns its problems, or none. */
public interface CollateralTierRule {
    List<String> check(CollateralTier item);
}
