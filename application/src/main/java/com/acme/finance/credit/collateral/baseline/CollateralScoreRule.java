package com.acme.finance.credit.collateral.baseline;

import java.util.List;

/** A rule a collateral score must pass. Check returns its problems, or none. */
public interface CollateralScoreRule {
    List<String> check(CollateralScore item);
}
