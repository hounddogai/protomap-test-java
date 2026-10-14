package com.acme.finance.credit.collateral.policy;

import java.util.List;

/** A rule a collateral policy must pass. Check returns its problems, or none. */
public interface CollateralPolicyRule {
    List<String> check(CollateralPolicy item);
}
