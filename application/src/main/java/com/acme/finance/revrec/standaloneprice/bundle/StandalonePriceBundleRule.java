package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;

/** A rule a standalone price bundle must pass. Check returns its problems, or none. */
public interface StandalonePriceBundleRule {
    List<String> check(StandalonePriceBundle item);
}
