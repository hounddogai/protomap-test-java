package com.acme.finance.closeops.elimination.slot;

import java.util.List;

/** A rule a pending elimination slot must pass. Check returns its problems, or none. */
public interface PendingEliminationSlotRule {
    List<String> check(PendingEliminationSlot item);
}
