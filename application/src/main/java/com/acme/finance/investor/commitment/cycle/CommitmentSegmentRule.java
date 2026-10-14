package com.acme.finance.investor.commitment.cycle;

import java.util.List;

/** A rule a commitment segment must pass. Check returns its problems, or none. */
public interface CommitmentSegmentRule {
    List<String> check(CommitmentSegment item);
}
