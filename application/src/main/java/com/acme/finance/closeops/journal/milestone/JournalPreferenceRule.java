package com.acme.finance.closeops.journal.milestone;

import java.util.List;

/** A rule a journal preference must pass. Check returns its problems, or none. */
public interface JournalPreferenceRule {
    List<String> check(JournalPreference item);
}
