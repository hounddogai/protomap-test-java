package com.acme.finance.taxops.taxlot.metric;

import java.util.List;

/** A rule a tiered tax lot tier must pass. Check returns its problems, or none. */
public interface TieredTaxLotTierRule {
    List<String> check(TieredTaxLotTier item);
}
