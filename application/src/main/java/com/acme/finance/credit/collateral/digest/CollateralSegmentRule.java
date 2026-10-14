package com.acme.finance.credit.collateral.digest;

import java.util.List;

/** A rule a collateral segment must pass. Check returns its problems, or none. */
public interface CollateralSegmentRule {
    List<String> check(CollateralSegment item);
}
