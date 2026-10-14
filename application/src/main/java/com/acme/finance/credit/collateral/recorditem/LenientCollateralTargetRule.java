package com.acme.finance.credit.collateral.recorditem;

import java.util.List;

/** A rule a lenient collateral target must pass. Check returns its problems, or none. */
public interface LenientCollateralTargetRule {
    List<String> check(LenientCollateralTarget item);
}
