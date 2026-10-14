package com.acme.finance.closeops.consolidation.bundle;

import java.util.List;

/** A rule a consolidation bundle must pass. Check returns its problems, or none. */
public interface ConsolidationBundleRule {
    List<String> check(ConsolidationBundle item);
}
