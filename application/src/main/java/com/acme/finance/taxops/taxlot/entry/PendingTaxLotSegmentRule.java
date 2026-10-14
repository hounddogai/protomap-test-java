package com.acme.finance.taxops.taxlot.entry;

import java.util.List;

/** A rule a pending tax lot segment must pass. Check returns its problems, or none. */
public interface PendingTaxLotSegmentRule {
    List<String> check(PendingTaxLotSegment item);
}
