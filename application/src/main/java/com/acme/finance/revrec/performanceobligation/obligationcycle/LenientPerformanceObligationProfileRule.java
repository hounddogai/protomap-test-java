package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;

/** A rule a lenient performance obligation profile must pass. Check returns its problems, or none. */
public interface LenientPerformanceObligationProfileRule {
    List<String> check(LenientPerformanceObligationProfile item);
}
