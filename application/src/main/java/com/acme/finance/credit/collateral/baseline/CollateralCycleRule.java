package com.acme.finance.credit.collateral.baseline;

import java.util.List;

/** A rule a collateral cycle must pass. Check returns its problems, or none. */
public interface CollateralCycleRule {
    List<String> check(CollateralCycle item);
}
