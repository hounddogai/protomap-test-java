package com.acme.finance.investor.nav.threshold;

import java.util.List;

/** A rule a nav segment must pass. Check returns its problems, or none. */
public interface NavSegmentRule {
    List<String> check(NavSegment item);
}
