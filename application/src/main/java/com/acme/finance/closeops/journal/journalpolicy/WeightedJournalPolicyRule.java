package com.acme.finance.closeops.journal.journalpolicy;

import java.util.List;

/** A rule a weighted journal policy must pass. Check returns its problems, or none. */
public interface WeightedJournalPolicyRule {
    List<String> check(WeightedJournalPolicy item);
}
