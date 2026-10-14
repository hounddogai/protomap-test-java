package com.acme.finance.taxops.nexus.score;

import java.util.List;

/** A rule a batched nexus ledger must pass. Check returns its problems, or none. */
public interface BatchedNexusLedgerRule {
    List<String> check(BatchedNexusLedger item);
}
