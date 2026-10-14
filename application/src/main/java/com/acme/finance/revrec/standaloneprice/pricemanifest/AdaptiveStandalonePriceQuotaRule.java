package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.List;

/** A rule a adaptive standalone price quota must pass. Check returns its problems, or none. */
public interface AdaptiveStandalonePriceQuotaRule {
    List<String> check(AdaptiveStandalonePriceQuota item);
}
