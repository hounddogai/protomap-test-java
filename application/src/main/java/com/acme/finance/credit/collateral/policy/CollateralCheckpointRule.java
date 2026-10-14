package com.acme.finance.credit.collateral.policy;

import java.util.List;

/** A rule a collateral checkpoint must pass. Check returns its problems, or none. */
public interface CollateralCheckpointRule {
    List<String> check(CollateralCheckpoint item);
}
