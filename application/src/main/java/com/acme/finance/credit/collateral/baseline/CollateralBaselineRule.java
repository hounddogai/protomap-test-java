package com.acme.finance.credit.collateral.baseline;

import java.util.List;

/** A rule a collateral baseline must pass. Check returns its problems, or none. */
public interface CollateralBaselineRule {
    List<String> check(CollateralBaseline item);
}
