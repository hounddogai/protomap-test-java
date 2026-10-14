package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;

/** A rule a adaptive standalone price bundle must pass. Check returns its problems, or none. */
public interface AdaptiveStandalonePriceBundleRule {
    List<String> check(AdaptiveStandalonePriceBundle item);
}
