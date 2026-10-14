package com.acme.finance.taxops.taxlot.rollup;

import java.util.List;

/** A rule a tax lot segment must pass. Check returns its problems, or none. */
public interface TaxLotSegmentRule {
    List<String> check(TaxLotSegment item);
}
