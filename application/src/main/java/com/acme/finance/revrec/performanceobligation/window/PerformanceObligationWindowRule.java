package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;

/** A rule a performance obligation window must pass. Check returns its problems, or none. */
public interface PerformanceObligationWindowRule {
    List<String> check(PerformanceObligationWindow item);
}
