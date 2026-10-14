package com.acme.finance.taxops.nexus.ledger;

import java.util.List;

/** A rule a seasonal nexus slot must pass. Check returns its problems, or none. */
public interface SeasonalNexusSlotRule {
    List<String> check(SeasonalNexusSlot item);
}
