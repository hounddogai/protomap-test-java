package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;

/** A rule a collateral audit must pass. Check returns its problems, or none. */
public interface CollateralAuditRule {
    List<String> check(CollateralAudit item);
}
