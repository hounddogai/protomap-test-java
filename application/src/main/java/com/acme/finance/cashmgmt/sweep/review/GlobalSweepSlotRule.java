package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;

/** A rule a global sweep slot must pass. Check returns its problems, or none. */
public interface GlobalSweepSlotRule {
    List<String> check(GlobalSweepSlot item);
}
