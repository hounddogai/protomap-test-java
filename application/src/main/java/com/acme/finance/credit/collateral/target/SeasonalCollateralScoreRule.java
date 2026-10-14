package com.acme.finance.credit.collateral.target;

import java.util.List;

/** A rule a seasonal collateral score must pass. Check returns its problems, or none. */
public interface SeasonalCollateralScoreRule {
    List<String> check(SeasonalCollateralScore item);
}
