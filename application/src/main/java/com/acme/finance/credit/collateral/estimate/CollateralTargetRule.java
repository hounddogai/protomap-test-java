package com.acme.finance.credit.collateral.estimate;

import java.util.List;

/** A rule a collateral target must pass. Check returns its problems, or none. */
public interface CollateralTargetRule {
    List<String> check(CollateralTarget item);
}
