package com.acme.finance.closeops.elimination.window;

import java.util.List;

/** A rule a elimination slot must pass. Check returns its problems, or none. */
public interface EliminationSlotRule {
    List<String> check(EliminationSlot item);
}
