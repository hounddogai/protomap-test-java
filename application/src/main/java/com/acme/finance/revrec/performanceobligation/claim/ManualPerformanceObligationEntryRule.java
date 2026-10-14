package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;

/** A rule a manual performance obligation entry must pass. Check returns its problems, or none. */
public interface ManualPerformanceObligationEntryRule {
    List<String> check(ManualPerformanceObligationEntry item);
}
