package com.acme.finance.revrec.standaloneprice.quota;

import java.util.List;

/** A rule a standalone price quota must pass. Check returns its problems, or none. */
public interface StandalonePriceQuotaRule {
    List<String> check(StandalonePriceQuota item);
}
