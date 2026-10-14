package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;

/** A rule a collateral ledger must pass. Check returns its problems, or none. */
public interface CollateralLedgerRule {
    List<String> check(CollateralLedger item);
}
