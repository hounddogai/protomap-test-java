package com.acme.finance.taxops.filing.filingentry;

import java.util.List;

/** A rule a weighted filing entry must pass. Check returns its problems, or none. */
public interface WeightedFilingEntryRule {
    List<String> check(WeightedFilingEntry item);
}
