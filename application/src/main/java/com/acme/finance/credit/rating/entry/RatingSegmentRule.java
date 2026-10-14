package com.acme.finance.credit.rating.entry;

import java.util.List;

/** A rule a rating segment must pass. Check returns its problems, or none. */
public interface RatingSegmentRule {
    List<String> check(RatingSegment item);
}
