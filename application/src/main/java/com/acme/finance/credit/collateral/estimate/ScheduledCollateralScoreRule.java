package com.acme.finance.credit.collateral.estimate;

import java.util.List;

/** A rule a scheduled collateral score must pass. Check returns its problems, or none. */
public interface ScheduledCollateralScoreRule {
    List<String> check(ScheduledCollateralScore item);
}
