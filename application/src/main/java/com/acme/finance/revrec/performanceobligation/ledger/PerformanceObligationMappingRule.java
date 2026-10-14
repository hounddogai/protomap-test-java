package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.List;

/** A rule a performance obligation mapping must pass. Check returns its problems, or none. */
public interface PerformanceObligationMappingRule {
    List<String> check(PerformanceObligationMapping item);
}
