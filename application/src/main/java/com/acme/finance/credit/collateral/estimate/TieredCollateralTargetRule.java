package com.acme.finance.credit.collateral.estimate;

import java.util.List;

/** A rule a tiered collateral target must pass. Check returns its problems, or none. */
public interface TieredCollateralTargetRule {
    List<String> check(TieredCollateralTarget item);
}
