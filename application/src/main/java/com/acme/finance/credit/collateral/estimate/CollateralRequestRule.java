package com.acme.finance.credit.collateral.estimate;

import java.util.List;

/** A rule a collateral request must pass. Check returns its problems, or none. */
public interface CollateralRequestRule {
    List<String> check(CollateralRequest item);
}
