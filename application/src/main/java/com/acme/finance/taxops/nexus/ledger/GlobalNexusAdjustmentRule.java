package com.acme.finance.taxops.nexus.ledger;

import java.util.List;

/** A rule a global nexus adjustment must pass. Check returns its problems, or none. */
public interface GlobalNexusAdjustmentRule {
    List<String> check(GlobalNexusAdjustment item);
}
