package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;

/** A rule a performance obligation manifest must pass. Check returns its problems, or none. */
public interface PerformanceObligationManifestRule {
    List<String> check(PerformanceObligationManifest item);
}
