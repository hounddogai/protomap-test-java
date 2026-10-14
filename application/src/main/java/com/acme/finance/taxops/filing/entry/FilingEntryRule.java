package com.acme.finance.taxops.filing.entry;

import java.util.List;

/** A rule a filing entry must pass. Check returns its problems, or none. */
public interface FilingEntryRule {
    List<String> check(FilingEntry item);
}
