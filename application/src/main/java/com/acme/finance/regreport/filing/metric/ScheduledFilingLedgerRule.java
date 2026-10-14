package com.acme.finance.regreport.filing.metric;

import java.util.List;

/** A rule a scheduled filing ledger must pass. Check returns its problems, or none. */
public interface ScheduledFilingLedgerRule {
    List<String> check(ScheduledFilingLedger item);
}
