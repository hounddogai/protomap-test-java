package com.acme.finance.closeops.journal.policy;

import java.util.List;

/** A rule a regional journal ledger must pass. Check returns its problems, or none. */
public interface RegionalJournalLedgerRule {
    List<String> check(RegionalJournalLedger item);
}
