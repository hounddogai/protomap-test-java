package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.List;

/** A rule a strict performance obligation checkpoint must pass. Check returns its problems, or none. */
public interface StrictPerformanceObligationCheckpointRule {
    List<String> check(StrictPerformanceObligationCheckpoint item);
}
