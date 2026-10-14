package com.acme.finance.revrec.performanceobligation.entry;

import java.util.List;

/** A rule a performance obligation entry must pass. Check returns its problems, or none. */
public interface PerformanceObligationEntryRule {
    List<String> check(PerformanceObligationEntry item);
}
