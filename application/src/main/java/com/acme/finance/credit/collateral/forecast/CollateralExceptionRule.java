package com.acme.finance.credit.collateral.forecast;

import java.util.List;

/** A rule a collateral exception must pass. Check returns its problems, or none. */
public interface CollateralExceptionRule {
    List<String> check(CollateralException item);
}
