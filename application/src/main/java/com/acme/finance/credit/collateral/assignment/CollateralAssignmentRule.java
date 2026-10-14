package com.acme.finance.credit.collateral.assignment;

import java.util.List;

/** A rule a collateral assignment must pass. Check returns its problems, or none. */
public interface CollateralAssignmentRule {
    List<String> check(CollateralAssignment item);
}
