package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.List;

/** A rule a pending standalone price quota must pass. Check returns its problems, or none. */
public interface PendingStandalonePriceQuotaRule {
    List<String> check(PendingStandalonePriceQuota item);
}
