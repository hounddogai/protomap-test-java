package com.acme.finance.credit.collateral.bundle;

import java.util.List;

/** A rule a batched collateral bundle must pass. Check returns its problems, or none. */
public interface BatchedCollateralBundleRule {
    List<String> check(BatchedCollateralBundle item);
}
