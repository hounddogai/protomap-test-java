package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;

/** A rule a collateral slot must pass. Check returns its problems, or none. */
public interface CollateralSlotRule {
    List<String> check(CollateralSlot item);
}
