package com.acme.finance.credit.collateral.segment;

import java.util.List;

/** A rule a batched collateral segment must pass. Check returns its problems, or none. */
public interface BatchedCollateralSegmentRule {
    List<String> check(BatchedCollateralSegment item);
}
