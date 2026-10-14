package com.acme.finance.cashmgmt.sweep.notice;

import java.util.List;

/** A rule a sweep slot must pass. Check returns its problems, or none. */
public interface SweepSlotRule {
    List<String> check(SweepSlot item);
}
