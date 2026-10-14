package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;

/** A rule a regional collateral cycle must pass. Check returns its problems, or none. */
public interface RegionalCollateralCycleRule {
    List<String> check(RegionalCollateralCycle item);
}
