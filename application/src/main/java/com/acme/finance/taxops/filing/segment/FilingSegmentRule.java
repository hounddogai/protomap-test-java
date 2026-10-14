package com.acme.finance.taxops.filing.segment;

import java.util.List;

/** A rule a filing segment must pass. Check returns its problems, or none. */
public interface FilingSegmentRule {
    List<String> check(FilingSegment item);
}
