package com.acme.finance.taxops.nexus.estimate;

import java.util.List;

/** A rule a nexus ledger must pass. Check returns its problems, or none. */
public interface NexusLedgerRule {
    List<String> check(NexusLedger item);
}
