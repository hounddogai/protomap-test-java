package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.List;

/** A rule a strict elimination segment must pass. Check returns its problems, or none. */
public interface StrictEliminationSegmentRule {
    List<String> check(StrictEliminationSegment item);
}
