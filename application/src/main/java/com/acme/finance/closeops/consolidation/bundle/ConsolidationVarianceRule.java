package com.acme.finance.closeops.consolidation.bundle;

import java.util.List;

/** A rule a consolidation variance must pass. Check returns its problems, or none. */
public interface ConsolidationVarianceRule {
    List<String> check(ConsolidationVariance item);
}
