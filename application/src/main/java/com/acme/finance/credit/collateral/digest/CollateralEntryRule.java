package com.acme.finance.credit.collateral.digest;

import java.util.List;

/** A rule a collateral entry must pass. Check returns its problems, or none. */
public interface CollateralEntryRule {
    List<String> check(CollateralEntry item);
}
