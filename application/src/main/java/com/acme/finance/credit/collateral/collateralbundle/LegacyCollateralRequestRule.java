package com.acme.finance.credit.collateral.collateralbundle;

import java.util.List;

/** A rule a legacy collateral request must pass. Check returns its problems, or none. */
public interface LegacyCollateralRequestRule {
    List<String> check(LegacyCollateralRequest item);
}
