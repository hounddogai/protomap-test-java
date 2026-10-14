package com.acme.finance.credit.collateral.batch;

import java.util.List;

/** A rule a capped collateral rollup must pass. Check returns its problems, or none. */
public interface CappedCollateralRollupRule {
    List<String> check(CappedCollateralRollup item);
}
