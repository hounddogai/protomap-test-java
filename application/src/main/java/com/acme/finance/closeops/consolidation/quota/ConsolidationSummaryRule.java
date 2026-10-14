package com.acme.finance.closeops.consolidation.quota;

import java.util.List;

/** A rule a consolidation summary must pass. Check returns its problems, or none. */
public interface ConsolidationSummaryRule {
    List<String> check(ConsolidationSummary item);
}
