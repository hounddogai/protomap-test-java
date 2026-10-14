package com.acme.finance.closeops.journal.policy;

import java.util.List;

/** A rule a journal ledger must pass. Check returns its problems, or none. */
public interface JournalLedgerRule {
    List<String> check(JournalLedger item);
}
