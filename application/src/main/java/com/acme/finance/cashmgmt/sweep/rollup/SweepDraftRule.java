package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.List;

/** A rule a sweep draft must pass. Check returns its problems, or none. */
public interface SweepDraftRule {
    List<String> check(SweepDraft item);
}
