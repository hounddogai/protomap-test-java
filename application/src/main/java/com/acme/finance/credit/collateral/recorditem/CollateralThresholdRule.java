package com.acme.finance.credit.collateral.recorditem;

import java.util.List;

/** A rule a collateral threshold must pass. Check returns its problems, or none. */
public interface CollateralThresholdRule {
    List<String> check(CollateralThreshold item);
}
