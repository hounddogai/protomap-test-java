package com.acme.finance.revrec.performanceobligation.template;

import java.util.List;

/** A rule a performance obligation override must pass. Check returns its problems, or none. */
public interface PerformanceObligationOverrideRule {
    List<String> check(PerformanceObligationOverride item);
}
