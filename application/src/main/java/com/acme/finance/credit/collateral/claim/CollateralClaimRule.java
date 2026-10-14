package com.acme.finance.credit.collateral.claim;

import java.util.List;

/** A rule a collateral claim must pass. Check returns its problems, or none. */
public interface CollateralClaimRule {
    List<String> check(CollateralClaim item);
}
