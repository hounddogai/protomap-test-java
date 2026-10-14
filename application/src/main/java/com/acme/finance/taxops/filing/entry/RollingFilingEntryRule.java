package com.acme.finance.taxops.filing.entry;

import java.util.List;

/** A rule a rolling filing entry must pass. Check returns its problems, or none. */
public interface RollingFilingEntryRule {
    List<String> check(RollingFilingEntry item);
}
