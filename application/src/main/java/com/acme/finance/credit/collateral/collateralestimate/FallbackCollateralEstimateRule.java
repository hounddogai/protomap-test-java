package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;

/** A rule a fallback collateral estimate must pass. Check returns its problems, or none. */
public interface FallbackCollateralEstimateRule {
    List<String> check(FallbackCollateralEstimate item);
}
