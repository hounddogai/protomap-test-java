package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.List;

/** A rule a performance obligation snapshot must pass. Check returns its problems, or none. */
public interface PerformanceObligationSnapshotRule {
    List<String> check(PerformanceObligationSnapshot item);
}
