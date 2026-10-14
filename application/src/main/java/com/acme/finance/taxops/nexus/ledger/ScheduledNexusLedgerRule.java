package com.acme.finance.taxops.nexus.ledger;

import java.util.List;

/** A rule a scheduled nexus ledger must pass. Check returns its problems, or none. */
public interface ScheduledNexusLedgerRule {
    List<String> check(ScheduledNexusLedger item);
}
