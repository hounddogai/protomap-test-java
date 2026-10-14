package com.acme.finance.closeops.journal.preference;

import java.util.List;

/** A rule a weighted journal preference must pass. Check returns its problems, or none. */
public interface WeightedJournalPreferenceRule {
    List<String> check(WeightedJournalPreference item);
}
