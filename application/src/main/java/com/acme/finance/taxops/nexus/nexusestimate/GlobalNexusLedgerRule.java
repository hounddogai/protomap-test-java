package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.List;

/** A rule a global nexus ledger must pass. Check returns its problems, or none. */
public interface GlobalNexusLedgerRule {
    List<String> check(GlobalNexusLedger item);
}
