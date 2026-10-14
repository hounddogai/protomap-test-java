package com.acme.finance.closeops.journal.quota;

import java.util.List;

/** A rule a journal quota must pass. Check returns its problems, or none. */
public interface JournalQuotaRule {
    List<String> check(JournalQuota item);
}
