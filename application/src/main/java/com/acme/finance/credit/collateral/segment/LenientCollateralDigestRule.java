package com.acme.finance.credit.collateral.segment;

import java.util.List;

/** A rule a lenient collateral digest must pass. Check returns its problems, or none. */
public interface LenientCollateralDigestRule {
    List<String> check(LenientCollateralDigest item);
}
