package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.List;

/** A rule a default performance obligation mapping must pass. Check returns its problems, or none. */
public interface DefaultPerformanceObligationMappingRule {
    List<String> check(DefaultPerformanceObligationMapping item);
}
