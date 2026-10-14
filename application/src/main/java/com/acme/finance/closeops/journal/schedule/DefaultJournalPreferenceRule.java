package com.acme.finance.closeops.journal.schedule;

import java.util.List;

/** A rule a default journal preference must pass. Check returns its problems, or none. */
public interface DefaultJournalPreferenceRule {
    List<String> check(DefaultJournalPreference item);
}
