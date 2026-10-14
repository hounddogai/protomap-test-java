package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.List;

/** A rule a batched collateral baseline must pass. Check returns its problems, or none. */
public interface BatchedCollateralBaselineRule {
    List<String> check(BatchedCollateralBaseline item);
}
