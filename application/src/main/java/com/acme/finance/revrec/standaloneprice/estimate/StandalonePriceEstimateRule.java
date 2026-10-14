package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;

/** A rule a standalone price estimate must pass. Check returns its problems, or none. */
public interface StandalonePriceEstimateRule {
    List<String> check(StandalonePriceEstimate item);
}
