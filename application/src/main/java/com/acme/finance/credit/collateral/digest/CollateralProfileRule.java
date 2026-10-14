package com.acme.finance.credit.collateral.digest;

import java.util.List;

/** A rule a collateral profile must pass. Check returns its problems, or none. */
public interface CollateralProfileRule {
    List<String> check(CollateralProfile item);
}
