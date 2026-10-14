package com.acme.finance.closeops.journal.baseline;

import java.util.List;

/** A rule a strict journal claim must pass. Check returns its problems, or none. */
public interface StrictJournalClaimRule {
    List<String> check(StrictJournalClaim item);
}
