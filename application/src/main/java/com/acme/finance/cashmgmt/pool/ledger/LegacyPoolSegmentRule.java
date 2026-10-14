package com.acme.finance.cashmgmt.pool.ledger;

import java.util.List;

/** A rule a legacy pool segment must pass. Check returns its problems, or none. */
public interface LegacyPoolSegmentRule {
    List<String> check(LegacyPoolSegment item);
}
