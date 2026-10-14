package com.acme.finance.credit.collateral.policy;

import java.util.List;

/** A rule a regional collateral target must pass. Check returns its problems, or none. */
public interface RegionalCollateralTargetRule {
    List<String> check(RegionalCollateralTarget item);
}
