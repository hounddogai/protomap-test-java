package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;

/** A rule a standalone price segment must pass. Check returns its problems, or none. */
public interface StandalonePriceSegmentRule {
    List<String> check(StandalonePriceSegment item);
}
