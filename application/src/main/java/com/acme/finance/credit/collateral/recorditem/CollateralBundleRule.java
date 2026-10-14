package com.acme.finance.credit.collateral.recorditem;

import java.util.List;

/** A rule a collateral bundle must pass. Check returns its problems, or none. */
public interface CollateralBundleRule {
    List<String> check(CollateralBundle item);
}
