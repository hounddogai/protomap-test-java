package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;

/** A rule a statutory return segment must pass. Check returns its problems, or none. */
public interface StatutoryReturnSegmentRule {
    List<String> check(StatutoryReturnSegment item);
}
