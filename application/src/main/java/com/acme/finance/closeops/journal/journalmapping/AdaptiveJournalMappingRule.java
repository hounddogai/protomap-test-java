package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;

/** A rule a adaptive journal mapping must pass. Check returns its problems, or none. */
public interface AdaptiveJournalMappingRule {
    List<String> check(AdaptiveJournalMapping item);
}
