package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.List;

/** A rule a lenient standalone price manifest must pass. Check returns its problems, or none. */
public interface LenientStandalonePriceManifestRule {
    List<String> check(LenientStandalonePriceManifest item);
}
