package com.acme.finance.cashmgmt.pool.slot;

import java.util.List;

/** A rule a adaptive pool slot must pass. Check returns its problems, or none. */
public interface AdaptivePoolSlotRule {
    List<String> check(AdaptivePoolSlot item);
}
