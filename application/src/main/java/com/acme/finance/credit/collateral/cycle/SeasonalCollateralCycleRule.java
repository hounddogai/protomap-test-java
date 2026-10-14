package com.acme.finance.credit.collateral.cycle;

import java.util.List;

/** A rule a seasonal collateral cycle must pass. Check returns its problems, or none. */
public interface SeasonalCollateralCycleRule {
    List<String> check(SeasonalCollateralCycle item);
}
