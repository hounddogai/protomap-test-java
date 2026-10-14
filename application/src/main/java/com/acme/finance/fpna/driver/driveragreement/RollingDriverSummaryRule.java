package com.acme.finance.fpna.driver.driveragreement;

import java.util.List;

/** A rule a rolling driver summary must pass. Check returns its problems, or none. */
public interface RollingDriverSummaryRule {
    List<String> check(RollingDriverSummary item);
}
