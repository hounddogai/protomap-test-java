package com.acme.finance.closeops.journal.forecast;

import java.util.List;

/** A rule a rolling journal claim must pass. Check returns its problems, or none. */
public interface RollingJournalClaimRule {
    List<String> check(RollingJournalClaim item);
}
