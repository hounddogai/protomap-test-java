package com.acme.finance.credit.collateral.batch;

import java.util.List;

/** A rule a manual collateral segment must pass. Check returns its problems, or none. */
public interface ManualCollateralSegmentRule {
    List<String> check(ManualCollateralSegment item);
}
