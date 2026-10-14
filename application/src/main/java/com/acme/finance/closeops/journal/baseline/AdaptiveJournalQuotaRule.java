package com.acme.finance.closeops.journal.baseline;

import java.util.List;

/** A rule a adaptive journal quota must pass. Check returns its problems, or none. */
public interface AdaptiveJournalQuotaRule {
    List<String> check(AdaptiveJournalQuota item);
}
