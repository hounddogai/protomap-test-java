package com.acme.finance.closeops.consolidation.segment;

import java.util.List;

/** A rule a consolidation segment must pass. Check returns its problems, or none. */
public interface ConsolidationSegmentRule {
    List<String> check(ConsolidationSegment item);
}
