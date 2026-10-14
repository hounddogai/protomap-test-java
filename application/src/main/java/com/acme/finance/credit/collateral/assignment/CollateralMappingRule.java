package com.acme.finance.credit.collateral.assignment;

import java.util.List;

/** A rule a collateral mapping must pass. Check returns its problems, or none. */
public interface CollateralMappingRule {
    List<String> check(CollateralMapping item);
}
