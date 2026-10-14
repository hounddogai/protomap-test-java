package com.acme.finance.credit.collateral.manifest;

import java.util.List;

/** A rule a collateral variance must pass. Check returns its problems, or none. */
public interface CollateralVarianceRule {
    List<String> check(CollateralVariance item);
}
