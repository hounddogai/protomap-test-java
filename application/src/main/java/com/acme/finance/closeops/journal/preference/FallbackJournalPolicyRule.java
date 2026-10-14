package com.acme.finance.closeops.journal.preference;

import java.util.List;

/** A rule a fallback journal policy must pass. Check returns its problems, or none. */
public interface FallbackJournalPolicyRule {
    List<String> check(FallbackJournalPolicy item);
}
