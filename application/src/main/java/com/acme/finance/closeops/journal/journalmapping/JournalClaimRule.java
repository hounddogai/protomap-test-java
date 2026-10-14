package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;

/** A rule a journal claim must pass. Check returns its problems, or none. */
public interface JournalClaimRule {
    List<String> check(JournalClaim item);
}
