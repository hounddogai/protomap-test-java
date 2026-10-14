package com.acme.finance.revrec.schedule.metric;

import java.util.List;

/** A rule a batched schedule ledger must pass. Check returns its problems, or none. */
public interface BatchedScheduleLedgerRule {
    List<String> check(BatchedScheduleLedger item);
}
