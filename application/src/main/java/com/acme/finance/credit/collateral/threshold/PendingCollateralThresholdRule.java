package com.acme.finance.credit.collateral.threshold;

import java.util.List;

/** A rule a pending collateral threshold must pass. Check returns its problems, or none. */
public interface PendingCollateralThresholdRule {
    List<String> check(PendingCollateralThreshold item);
}
