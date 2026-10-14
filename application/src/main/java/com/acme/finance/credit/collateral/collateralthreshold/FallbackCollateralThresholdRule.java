package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.List;

/** A rule a fallback collateral threshold must pass. Check returns its problems, or none. */
public interface FallbackCollateralThresholdRule {
    List<String> check(FallbackCollateralThreshold item);
}
