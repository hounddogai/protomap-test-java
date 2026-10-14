package com.acme.finance.cashmgmt.sweep.slot;

import java.util.List;

/** A rule a default sweep slot must pass. Check returns its problems, or none. */
public interface DefaultSweepSlotRule {
    List<String> check(DefaultSweepSlot item);
}
