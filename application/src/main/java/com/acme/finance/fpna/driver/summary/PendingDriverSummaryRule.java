package com.acme.finance.fpna.driver.summary;

import java.util.List;

/** A rule a pending driver summary must pass. Check returns its problems, or none. */
public interface PendingDriverSummaryRule {
    List<String> check(PendingDriverSummary item);
}
