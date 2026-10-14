package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.List;

/** A rule a legacy collateral entry must pass. Check returns its problems, or none. */
public interface LegacyCollateralEntryRule {
    List<String> check(LegacyCollateralEntry item);
}
