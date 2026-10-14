package com.acme.finance.closeops.journal.baseline;

import java.util.List;

/** A rule a journal baseline must pass. Check returns its problems, or none. */
public interface JournalBaselineRule {
    List<String> check(JournalBaseline item);
}
