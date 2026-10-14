package com.acme.finance.credit.collateral.digest;

import java.util.List;

/** A rule a collateral digest must pass. Check returns its problems, or none. */
public interface CollateralDigestRule {
    List<String> check(CollateralDigest item);
}
