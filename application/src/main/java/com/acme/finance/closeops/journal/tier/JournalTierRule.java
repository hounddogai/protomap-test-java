package com.acme.finance.closeops.journal.tier;

import java.util.List;

/** A rule a journal tier must pass. Check returns its problems, or none. */
public interface JournalTierRule {
    List<String> check(JournalTier item);
}
