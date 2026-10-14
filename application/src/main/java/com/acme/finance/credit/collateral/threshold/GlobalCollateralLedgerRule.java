package com.acme.finance.credit.collateral.threshold;

import java.util.List;

/** A rule a global collateral ledger must pass. Check returns its problems, or none. */
public interface GlobalCollateralLedgerRule {
    List<String> check(GlobalCollateralLedger item);
}
