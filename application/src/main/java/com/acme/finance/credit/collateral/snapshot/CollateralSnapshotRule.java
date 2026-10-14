package com.acme.finance.credit.collateral.snapshot;

import java.util.List;

/** A rule a collateral snapshot must pass. Check returns its problems, or none. */
public interface CollateralSnapshotRule {
    List<String> check(CollateralSnapshot item);
}
