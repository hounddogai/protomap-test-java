package com.acme.finance.closeops.journal.policy;

import java.util.List;

/** A rule a journal policy must pass. Check returns its problems, or none. */
public interface JournalPolicyRule {
    List<String> check(JournalPolicy item);
}
