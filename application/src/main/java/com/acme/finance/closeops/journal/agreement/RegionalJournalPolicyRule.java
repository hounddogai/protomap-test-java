package com.acme.finance.closeops.journal.agreement;

import java.util.List;

/** A rule a regional journal policy must pass. Check returns its problems, or none. */
public interface RegionalJournalPolicyRule {
    List<String> check(RegionalJournalPolicy item);
}
